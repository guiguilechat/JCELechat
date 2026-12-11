package fr.guiguilechat.jcelechat.libs.httpsde.compiled.freelanceJobSchemas;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LfreelanceJobSchemas
    extends IntegerIndexCache<EfreelanceJobSchemas>
{
    private final SDECatalog datasource;

    public LfreelanceJobSchemas(SDECatalog datasource) {
        super(EfreelanceJobSchemas.class);
        this.datasource = datasource;
    }

    protected int extractId(EfreelanceJobSchemas object) {
        return (object.major);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/freelanceJobSchemas.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EfreelanceJobSchemas o) {
        o.catalog(datasource);
    }
}
