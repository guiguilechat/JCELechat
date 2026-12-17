package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSolarSystems;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapSolarSystems
    extends IntegerIndexCache<EmapSolarSystems>
{
    private final SDECatalog datasource;

    public LmapSolarSystems(SDECatalog datasource) {
        super(EmapSolarSystems.class);
        this.datasource = datasource;
    }

    protected int extractId(EmapSolarSystems object) {
        return (object.solarSystemID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/mapSolarSystems.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmapSolarSystems o) {
        o.catalog(datasource);
    }
}
