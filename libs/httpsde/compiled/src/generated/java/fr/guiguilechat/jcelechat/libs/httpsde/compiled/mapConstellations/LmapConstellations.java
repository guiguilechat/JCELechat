package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapConstellations;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapConstellations
    extends ACachedLinesFetcher<EmapConstellations>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/mapConstellations.schema.json";

    public LmapConstellations(SDECatalog datasource) {
        super(EmapConstellations.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/mapConstellations.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
