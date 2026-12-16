package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapAsteroidBelts;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapAsteroidBelts
    extends IntegerIndexCache<EmapAsteroidBelts>
{
    private final SDECatalog datasource;

    public LmapAsteroidBelts(SDECatalog datasource) {
        super(EmapAsteroidBelts.class);
        this.datasource = datasource;
    }

    protected int extractId(EmapAsteroidBelts object) {
        return (object.asteroidBeltID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/mapAsteroidBelts.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmapAsteroidBelts o) {
        o.catalog(datasource);
    }
}
