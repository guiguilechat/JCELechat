package fr.guiguilechat.jcelechat.libs.httpsde.compiled.metaGroups;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmetaGroups
    extends IntegerIndexCache<EmetaGroups>
{
    private final SDECatalog datasource;

    public LmetaGroups(SDECatalog datasource) {
        super(EmetaGroups.class);
        this.datasource = datasource;
    }

    protected int extractId(EmetaGroups object) {
        return (object.metaGroupID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/metaGroups.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmetaGroups o) {
        o.catalog(datasource);
    }
}
