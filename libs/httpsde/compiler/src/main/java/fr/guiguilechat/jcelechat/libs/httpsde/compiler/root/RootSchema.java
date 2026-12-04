package fr.guiguilechat.jcelechat.libs.httpsde.compiler.root;

import java.util.LinkedHashMap;

public class RootSchema {

	public int buildNumber;
	public String release;
	public String releaseDate;
	public LinkedHashMap<String, TableSpec> tables = new LinkedHashMap<>();
}
