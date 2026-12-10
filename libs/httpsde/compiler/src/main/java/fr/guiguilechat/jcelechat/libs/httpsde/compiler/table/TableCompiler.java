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
import java.util.zip.GZIPInputStream;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.helger.jcodemodel.AbstractJClass;
import com.helger.jcodemodel.AbstractJType;
import com.helger.jcodemodel.JDefinedClass;
import com.helger.jcodemodel.JMod;
import com.helger.jcodemodel.JPackage;
import com.helger.jcodemodel.exceptions.JCodeModelException;

import fr.guiguilechat.jcelechat.libs.httpsde.compiler.HttpSdeCompiler;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.root.TableSpec;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.schema.JsonArrayItems;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.schema.JsonProperty;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.schema.JsonSchema;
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

	public void addFields() {
		addFields(tableClass(), schema());
	}

	protected void addFields(JDefinedClass cl, JsonProperty prop) {
		for (Entry<String, JsonProperty> fieldEntry : prop.properties.entrySet()) {
			String fieldName = fieldEntry.getKey();
			JsonProperty fieldData = fieldEntry.getValue();
			cl.field(JMod.PUBLIC, resolveType(cl, fieldData, fieldName), fieldName);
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

	public void addLoader() {
		loader().addDataSource();
	}

}
