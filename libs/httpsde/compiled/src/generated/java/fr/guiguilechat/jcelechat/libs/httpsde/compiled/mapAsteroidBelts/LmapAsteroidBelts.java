package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapAsteroidBelts;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapAsteroidBelts
    extends ACachedLinesFetcher<EmapAsteroidBelts>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/mapAsteroidBelts.schema.json";

    public LmapAsteroidBelts(SDECatalog datasource) {
        super(EmapAsteroidBelts.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/mapAsteroidBelts.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
