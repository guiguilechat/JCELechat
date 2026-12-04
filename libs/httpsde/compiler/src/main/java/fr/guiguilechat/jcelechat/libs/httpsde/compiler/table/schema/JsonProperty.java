package fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.schema;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonAnySetter;

/// common for root schema and property schema
public class JsonProperty {

	@JsonAnySetter
	public final LinkedHashMap<String, Object> _extras = new LinkedHashMap<>();

	public boolean additionalProperties = false;

	// only present for type=array
	public JsonArrayItems items = null;

	public LinkedHashMap<String, JsonProperty> properties = new LinkedHashMap<>();

	public List<String> required = new ArrayList<>();

	public JsonType type;

}
