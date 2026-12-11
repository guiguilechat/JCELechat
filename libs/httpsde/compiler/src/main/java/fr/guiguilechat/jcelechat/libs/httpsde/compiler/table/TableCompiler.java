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
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.zip.GZIPInputStream;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.helger.jcodemodel.AbstractJClass;
import com.helger.jcodemodel.AbstractJType;
import com.helger.jcodemodel.JDefinedClass;
import com.helger.jcodemodel.JExpr;
import com.helger.jcodemodel.JFieldVar;
import com.helger.jcodemodel.JMod;
import com.helger.jcodemodel.JPackage;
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
			JFieldVar field = cl.field(JMod.PUBLIC, resolveType(cl, fieldData, fieldName), fieldName);
			if (prop.format != null && !prop.format.isBlank()) {
				field.javadoc().add("format : " + prop.format);
			}
			CrossResourceName crn = crossField(fieldName, fieldData.type);
			if (crn != null) {
				System.out.println("cross field " + cl.name() + "." + fieldName + " → " + crn.resourceName());
				new JLazy(cl, compiler().resourceType(crn.resourceName()), crn.fieldName())
						.init(JExpr.invoke(compiler().datasourceFieldName()).invoke(crn.resourceName()).invoke("byId")
								.arg(field))
				;
			}
		}
	}

	protected AbstractJType resolveType(JDefinedClass parent, JsonProperty prop, String fieldName) {
		if (prop.$ref != null) {
			return resolveRef(parent, prop.$ref);
		}
		return switch (prop.type) {
		case ARRAY -> resolveArrayType(parent, prop.items);
		case BOOLEAN -> _ref(boolean.class);
		case INTEGER -> resolveIntegerType(prop.format);
		case NUMBER -> _ref(BigDecimal.class);
		case OBJECT -> resolvePropertyType(parent, prop, fieldName);
		case STRING -> _ref(String.class);
		default -> throw new IllegalArgumentException("Unexpected value: " + prop.type);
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

	protected AbstractJType resolveArrayType(JDefinedClass parent, JsonArrayItems items) {
		return _ref(Object.class).array();
	}

	protected AbstractJType resolvePropertyType(JDefinedClass parent, JsonProperty prop, String fieldName) {
		return _ref(Object.class);
	}

	/// find out if a property should also be a reference to a cross resource, using
	/// PK and cross fields.
	protected CrossResourceName crossField(String propertyName, JsonType propertyType) {
		if (propertyName == null || propertyType == null) {
			return null;
		}
		Entry<String, JsonProperty> pkData = pkProperty();
		// PK property is not cross field
		if (pkData != null && pkData.getKey().equals(propertyName)) {
			return null;
		} else {
			return compiler().crossField(propertyName, propertyType.name().toLowerCase());
		}
	}

	protected void applyPk(JFieldVar pkField) {
		pkField.javadoc().add("PK field");
	}

	public void addLoader() {
		loader().addDataSource();
	}

}
