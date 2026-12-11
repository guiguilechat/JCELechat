package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapPlanets;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapPlanets
    extends IntegerIndexCache<EmapPlanets>
{
    private final SDECatalog datasource;

    public LmapPlanets(SDECatalog datasource) {
        super(EmapPlanets.class);
        this.datasource = datasource;
    }

    protected int extractId(EmapPlanets object) {
        return (object.planetID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/mapPlanets.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmapPlanets o) {
        o.catalog(datasource);
    }
}
