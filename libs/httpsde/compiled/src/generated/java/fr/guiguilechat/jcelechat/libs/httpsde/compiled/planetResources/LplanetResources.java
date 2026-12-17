package fr.guiguilechat.jcelechat.libs.httpsde.compiled.planetResources;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LplanetResources
    extends IntegerIndexCache<EplanetResources>
{
    private final SDECatalog datasource;

    public LplanetResources(SDECatalog datasource) {
        super(EplanetResources.class);
        this.datasource = datasource;
    }

    protected int extractId(EplanetResources object) {
        return (object.celestialID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/planetResources.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EplanetResources o) {
        o.catalog(datasource);
    }
}
