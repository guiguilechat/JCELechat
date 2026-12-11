package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapConstellations;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapConstellations
    extends IntegerIndexCache<EmapConstellations>
{
    private final SDECatalog datasource;

    public LmapConstellations(SDECatalog datasource) {
        super(EmapConstellations.class);
        this.datasource = datasource;
    }

    protected int extractId(EmapConstellations object) {
        return (object.constellationID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/mapConstellations.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmapConstellations o) {
        o.catalog(datasource);
    }
}
