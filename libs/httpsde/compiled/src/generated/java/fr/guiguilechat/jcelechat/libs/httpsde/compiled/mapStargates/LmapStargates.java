package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapStargates;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapStargates
    extends IntegerIndexCache<EmapStargates>
{
    private final SDECatalog datasource;

    public LmapStargates(SDECatalog datasource) {
        super(EmapStargates.class);
        this.datasource = datasource;
    }

    protected int extractId(EmapStargates object) {
        return (object.stargateID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/mapStargates.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmapStargates o) {
        o.catalog(datasource);
    }
}
