package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSolarSystems;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapSolarSystems
    extends ACachedLinesFetcher<EmapSolarSystems>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/mapSolarSystems.schema.json";

    public LmapSolarSystems(SDECatalog datasource) {
        super(EmapSolarSystems.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/mapSolarSystems.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
