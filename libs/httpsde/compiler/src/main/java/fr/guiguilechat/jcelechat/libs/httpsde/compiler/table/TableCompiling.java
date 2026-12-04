package fr.guiguilechat.jcelechat.libs.httpsde.compiler.table;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.zip.GZIPInputStream;

import com.fasterxml.jackson.databind.ObjectMapper;

import fr.guiguilechat.jcelechat.libs.httpsde.compiler.root.TableSpec;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.schema.JsonSchema;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;

@RequiredArgsConstructor
@Getter
@Accessors(fluent = true)
public class TableCompiling {

	@Getter(lazy = true, value = AccessLevel.PROTECTED)
	private final static ObjectMapper mapper = new ObjectMapper();

	private final String name;
	private final TableSpec specification;

	@Getter(lazy = true)
	private final JsonSchema schema = loadSchema(specification.jsonl.recordSchemaUrl);

	protected static JsonSchema loadSchema(String url) {
		try {
			// InputStreamReader reader = new InputStreamReader(loadInputStream(url));
			// String content = reader.readAllAsString();
			// System.out.println(content);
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
}
