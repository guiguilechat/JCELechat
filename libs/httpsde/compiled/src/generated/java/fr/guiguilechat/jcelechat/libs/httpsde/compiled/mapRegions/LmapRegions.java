package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapRegions;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapRegions
    extends ACachedLinesFetcher<EmapRegions>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/mapRegions.schema.json";

    public LmapRegions(SDECatalog datasource) {
        super(EmapRegions.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/mapRegions.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
