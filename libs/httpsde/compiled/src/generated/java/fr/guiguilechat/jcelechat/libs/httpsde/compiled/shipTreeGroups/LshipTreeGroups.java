package fr.guiguilechat.jcelechat.libs.httpsde.compiled.shipTreeGroups;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LshipTreeGroups
    extends IntegerIndexCache<EshipTreeGroups>
{
    private final SDECatalog datasource;

    public LshipTreeGroups(SDECatalog datasource) {
        super(EshipTreeGroups.class);
        this.datasource = datasource;
    }

    protected int extractId(EshipTreeGroups object) {
        return (object.groupID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/shipTreeGroups.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EshipTreeGroups o) {
        o.catalog(datasource);
    }
}
