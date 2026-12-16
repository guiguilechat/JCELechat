package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapRegions;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapRegions
    extends IntegerIndexCache<EmapRegions>
{
    private final SDECatalog datasource;

    public LmapRegions(SDECatalog datasource) {
        super(EmapRegions.class);
        this.datasource = datasource;
    }

    protected int extractId(EmapRegions object) {
        return (object.regionID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/mapRegions.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmapRegions o) {
        o.catalog(datasource);
    }
}
