package fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.schema;

import java.util.LinkedHashMap;

// read only schema
public class JsonSchema extends JsonProperty {

	public LinkedHashMap<String, JsonProperty> $defs = new LinkedHashMap<>();

	public String $schema;

}
