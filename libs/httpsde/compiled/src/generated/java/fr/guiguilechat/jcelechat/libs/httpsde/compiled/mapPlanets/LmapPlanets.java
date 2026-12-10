package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapPlanets;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapPlanets
    extends ACachedLinesFetcher<EmapPlanets>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/mapPlanets.schema.json";

    public LmapPlanets(SDECatalog datasource) {
        super(EmapPlanets.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/mapPlanets.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
