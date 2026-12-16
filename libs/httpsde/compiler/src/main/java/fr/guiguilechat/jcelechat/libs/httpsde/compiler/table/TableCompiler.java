package fr.guiguilechat.jcelechat.libs.httpsde.compiler.table;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.zip.GZIPInputStream;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.helger.jcodemodel.*;
import com.helger.jcodemodel.exceptions.JCodeModelException;
import com.helger.jcodemodel.patterns.JLazy;

import fr.guiguilechat.jcelechat.libs.httpsde.compiler.HttpSdeCompiler;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.HttpSdeCompiler.CrossResourceName;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.root.TableSpec;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.schema.JsonArrayItems;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.schema.JsonProperty;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.schema.JsonSchema;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.schema.JsonType;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;

/// stateful table compiling data
@RequiredArgsConstructor
@Getter
@Accessors(fluent = true)
public class TableCompiler {

	@Getter(lazy = true, value = AccessLevel.PROTECTED)
	private final static ObjectMapper mapper = new ObjectMapper();

	private final HttpSdeCompiler compiler;

	protected AbstractJType _ref(Class<?> clazz) {
		return compiler.model()._ref(clazz);
	}

	protected AbstractJClass ref(Class<?> clazz) {
		return compiler.model().ref(clazz);
	}

	private final String name;
	private final TableSpec specification;

	@Getter(lazy = true)
	private final JPackage classPackage = compiler.classPackage(name);

	@Getter(lazy = true)
	private final JsonSchema schema = loadSchema(specification.jsonl.recordSchemaUrl);

	protected static JsonSchema loadSchema(String url) {
		try {
			return mapper().readerFor(JsonSchema.class).readValue(loadInputStream(url));
		} catch (IOException e) {
			throw new RuntimeException(e);
		}

	}

	/// load a potential gzip encoded uri, after decoding it if necessary
	public static InputStream loadInputStream(String url) {
		try {
			HttpRequest request =
					HttpRequest.newBuilder(URI.create(url))
							.build();
			HttpResponse<InputStream> response =
					HttpClient
							.newBuilder()
							.followRedirects(Redirect.ALWAYS)
							.build()
							.send(request, BodyHandlers.ofInputStream());
			return decodeIfNeeded(response);
		} catch (IOException | InterruptedException e) {
			throw new RuntimeException(e);
		}
	}

	public static InputStream decodeIfNeeded(HttpResponse<InputStream> response) throws IOException {
		// System.out.println(response.headers());
		String encoding = response.headers().firstValue("Content-Encoding").orElse("");
		return switch (encoding) {
		case "" -> response.body();
		case "gzip" -> new GZIPInputStream(response.body());
		default ->
				throw new UnsupportedOperationException(
						"Unexpected Content-Encoding: " + encoding);
		};

	}

	@Getter(lazy = true)
	private final TableLoaderCompiler loader = new TableLoaderCompiler(this);

	@Getter(lazy = true)
	private final JDefinedClass tableClass = makeTableClass();

	protected JDefinedClass makeTableClass() {
		try {
			JDefinedClass tableClass = classPackage()._class(JMod.PUBLIC, "E" + name);
			tableClass._extends(compiler.aDataSourcedClass());
			return tableClass;
		} catch (JCodeModelException e) {
			throw new RuntimeException(e);
		}
	}

	/// the table property that is the primary key for indexing, searching them. Key
	/// is name, value is description.
	@Getter(lazy = true)
	private final Entry<String, JsonProperty> pkProperty = makePkProperty();

	protected Entry<String, JsonProperty> makePkProperty() {
		if (compiler().tablePkTag() != null) {
			Object pkFieldObj = schema()._extras.get(compiler().tablePkTag());
			String pkFieldName = pkFieldObj == null ? null : pkFieldObj.toString();
			if (pkFieldName != null && !pkFieldName.isBlank()) {
				for (Entry<String, JsonProperty> e : schema().properties.entrySet()) {
					if (e.getKey().equals(pkFieldName)) {
						return e;
					}
				}
				System.err.println("could not find pk property for name " + pkFieldName + "in table " + name);
			}
		}
		return null;
	}

	/// call the consumer if a primary key property is set.
	public void ifPkProperty(BiConsumer<String, JsonProperty> consumer) {
		Entry<String, JsonProperty> pkData = pkProperty();
		if (pkData != null) {
			consumer.accept(pkData.getKey(), pkData.getValue());
		}
	}

	public void addFields() {
		schemaURL();
		addFields(tableClass(), schema());
		ifPkProperty((fieldName, _) -> {
			JFieldVar f = tableClass().fields().get(fieldName);
			if (f != null) {
				applyPk(f);
			}
		});
	}

	@Getter(lazy = true)
	private final JFieldVar schemaURL =
			tableClass().field(JMod.PUBLIC_STATIC_FINAL, ref(String.class), "SCHEMAURL",
					JExpr.lit(specification().jsonl.recordSchemaUrl));

	protected void addFields(JDefinedClass cl, JsonProperty prop) {
		for (Entry<String, JsonProperty> fieldEntry : prop.properties.entrySet()) {
			String fieldName = fieldEntry.getKey();
			JsonProperty fieldData = fieldEntry.getValue();
			/// alias to be used by json parser. not same as name for
			/// reserved/invalid identifiers
			String fieldAlias = fieldName;
			// check name validity
			if (!JJavaName.isJavaIdentifier(fieldName)) {
				fieldName = "_" + fieldName;
			}
			JFieldVar field = cl.field(JMod.PUBLIC, resolveType(cl, fieldName, fieldData), fieldName);
			if (!fieldAlias.equals(fieldName)) {
				field.annotate(JsonAlias.class).param(fieldAlias);
			}
			if (prop.format != null && !prop.format.isBlank()) {
				field.javadoc().add("format : " + prop.format);
			}

			if (fieldData.type == JsonType.ARRAY) {
				CrossResourceName crn = crossField(fieldName, fieldData.items.type);
				if (crn != null) {
					System.out.println("crossarray\t" + cl.name() + "." + fieldName + " → " + crn.resourceName());
					// List<ResType> crossName
					JLazy jl =
							new JLazy(cl, ref(List.class).narrow(compiler().resourceType(crn.resourceName())), crn.fieldName());
					record Streaming(AbstractJClass StreamClass, String mapMethodName) {
					}
					Streaming streaming = switch (fieldData.items.type) {
					case INTEGER -> new Streaming(ref(IntStream.class), "mapToObj");
					default -> new Streaming(ref(Stream.class), "map");
					};
					JInvocation init =
							// Stream.of(propertyName)
							streaming.StreamClass().staticInvoke("of").arg(field)
									// .map(catalog().resourceName()::byId)
									.invoke(streaming.mapMethodName()).arg(
											new JLambdaMethodRef(JExpr.invoke(compiler().datasourceFieldName()).invoke(crn.resourceName()),
													"byId"))
									// .toList()
									.invoke("toList");
					jl.init(init);
				}
			} else {
				CrossResourceName crn = crossField(fieldName, fieldData.type);
				if (crn != null) {
					System.out.println("crossfield\t" + cl.name() + "." + fieldName + " → " + crn.resourceName());
					new JLazy(cl, compiler().resourceType(crn.resourceName()), crn.fieldName())
							.init(JExpr.invoke(compiler().datasourceFieldName()).invoke(crn.resourceName()).invoke("byId")
									.arg(field));
				}
			}
		}
	}

	protected AbstractJType resolveType(JDefinedClass parent, String fieldName, JsonProperty fieldData) {
		if (fieldData.$ref != null) {
			return resolveRef(parent, fieldData.$ref);
		}
		return switch (fieldData.type) {
		case ARRAY -> resolveArrayType(parent, fieldData.items, fieldName);
		case BOOLEAN -> _ref(boolean.class);
		case INTEGER -> resolveIntegerType(fieldData.format);
		case NUMBER -> _ref(BigDecimal.class);
		case OBJECT -> resolveObjectType(parent, fieldData, fieldName);
		case STRING -> _ref(String.class);
		default -> throw new IllegalArgumentException("Unexpected value: " + fieldData.type);
		};
	}

	protected AbstractJType resolveIntegerType(String format) {
		return switch (format) {
		case "int64" -> _ref(long.class);
		case null, default -> _ref(int.class);
		};
	}

	private final LinkedHashMap<String, JDefinedClass> references = new LinkedHashMap<>();

	protected AbstractJType resolveRef(JDefinedClass parent, String refName) {
		refName = refName.replace("#/$defs/", "");
		JDefinedClass ret = references.get(refName);
		if (ret != null) {
			return ret;
		}
		JsonProperty def = schema().$defs.get(refName);
		if (def == null) {
			throw new NullPointerException("could not resolve ref " + refName + "; refs are" + schema().$defs.keySet());
		}
		try {
			JDefinedClass cl = tableClass()._class(JMod.PUBLIC, refName);
			references.put(refName, cl);
			addFields(cl, def);
			return cl;
		} catch (JCodeModelException e) {
			throw new RuntimeException(e);
		}
	}

	protected AbstractJType resolveArrayType(JDefinedClass parent, JsonArrayItems items, String fieldName) {
		AbstractJType componentType = resolveType(parent, fieldName, items);
		return componentType.array();
	}

	protected AbstractJType resolveObjectType(JDefinedClass parent, JsonProperty prop, String fieldName) {
		try {
			JDefinedClass cl = parent._class(JMod.PUBLIC, "O" + fieldName);
			addFields(cl, prop);
			return cl;
		} catch (JCodeModelException e) {
			throw new RuntimeException(e);
		}
	}

	/// find out if a property should also be a reference to a cross resource, using
	/// PK and cross fields.
	protected CrossResourceName crossField(String propertyName, JsonType propertyType) {
		if (propertyName == null || propertyType == null) {
			return null;
		}
		CrossResourceName ret = compiler().crossField(propertyName, propertyType.name().toLowerCase());
		if (ret == null) {
			return ret;
		}
		Entry<String, JsonProperty> pkData = pkProperty();
		// PK property is not cross field, unless refering a different resource
		if (pkData != null
				&& pkData.getKey().equals(propertyName)
				&& ret.resourceName().equals(name())) {
			return null;
		}
		return ret;
	}

	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException();
	}

	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException();
	}

	protected void applyPk(JFieldVar pkField) {
		pkField.javadoc().add("PK field");
		boolean primitive = pkField.type().isPrimitive();

		JMethod hcMeth = tableClass().method(JMod.PUBLIC, _ref(int.class), "hashCode");
		hcMeth.annotate(Override.class);
		hcMeth.body()._return(primitive ? JExpr.cast(_ref(int.class), pkField) : pkField.invoke("hashCode"));

		JMethod eqMeth = tableClass().method(JMod.PUBLIC, _ref(boolean.class), "equals");
		eqMeth.annotate(Override.class);
		JVar obj = eqMeth.param(ref(Object.class), "obj");
		eqMeth.body()._return(
				obj.neNull()
						.cand(obj.invoke("getClass").invoke("equals").arg(JExpr.invoke("getClass")))
						.cand(primitive
								? JExpr.cast(tableClass(), obj).ref(pkField).eq(pkField)
								: JExpr.cast(tableClass(), obj).ref(pkField).invoke("equals").arg(pkField)));

	}

	public void addLoader() {
		loader().addDataSource();
	}

}
