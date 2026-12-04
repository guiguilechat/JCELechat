package fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.schema;

import com.fasterxml.jackson.annotation.JsonAlias;

public enum JsonType {

	@JsonAlias("array")
	ARRAY,
	@JsonAlias("boolean")
	BOOLEAN,
	@JsonAlias("integer")
	INTEGER,
	@JsonAlias("number")
	NUMBER,
	@JsonAlias("object")
	OBJECT,
	@JsonAlias("string")
	STRING,
	;

}
