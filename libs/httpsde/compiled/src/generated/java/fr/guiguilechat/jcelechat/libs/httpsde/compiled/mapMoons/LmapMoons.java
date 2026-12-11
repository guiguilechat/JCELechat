package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapMoons;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapMoons
    extends IntegerIndexCache<EmapMoons>
{
    private final SDECatalog datasource;

    public LmapMoons(SDECatalog datasource) {
        super(EmapMoons.class);
        this.datasource = datasource;
    }

    protected int extractId(EmapMoons object) {
        return (object.moonID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/mapMoons.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmapMoons o) {
        o.catalog(datasource);
    }
}
