package fr.guiguilechat.jcelechat.libs.httpsde.compiled.schoolMap;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LschoolMap
    extends ACachedLinesFetcher<EschoolMap>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/schoolMap.schema.json";

    public LschoolMap(SDECatalog datasource) {
        super(EschoolMap.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/schoolMap.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
