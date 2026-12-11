package fr.guiguilechat.jcelechat.libs.httpsde.compiled.marketGroups;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmarketGroups
    extends IntegerIndexCache<EmarketGroups>
{
    private final SDECatalog datasource;

    public LmarketGroups(SDECatalog datasource) {
        super(EmarketGroups.class);
        this.datasource = datasource;
    }

    protected int extractId(EmarketGroups object) {
        return (object.marketGroupID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/marketGroups.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmarketGroups o) {
        o.catalog(datasource);
    }
}
