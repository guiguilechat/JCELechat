package fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.schema;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonAnySetter;

/// common for root schema and property schema
public class JsonProperty {

	/// retrieve all the non-standard properties
	@JsonAnySetter
	public final LinkedHashMap<String, Object> _extras = new LinkedHashMap<>();

	public boolean additionalProperties = false;

	public String format = null;

	// only present for type=array
	public JsonArrayItems items = null;

	public LinkedHashMap<String, JsonProperty> properties = new LinkedHashMap<>();

	public List<String> required = new ArrayList<>();

	public JsonType type;

	public String $ref;

	@Override
	public boolean equals(Object obj) {
		if (obj == null || obj.getClass() != this.getClass()) {
			return false;
		}
		JsonProperty other = (JsonProperty) obj;
		if (!other._extras.equals(_extras)) {
			return false;
		}
		if (other.additionalProperties != additionalProperties) {
			return false;
		}
		if (!Objects.equals(items, other.items)) {
			return false;
		}
		return true;
	}

}
