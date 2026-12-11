package fr.guiguilechat.jcelechat.libs.httpsde.compiled.shipTreeFactions;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LshipTreeFactions
    extends IntegerIndexCache<EshipTreeFactions>
{
    private final SDECatalog datasource;

    public LshipTreeFactions(SDECatalog datasource) {
        super(EshipTreeFactions.class);
        this.datasource = datasource;
    }

    protected int extractId(EshipTreeFactions object) {
        return (object.factionID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/shipTreeFactions.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EshipTreeFactions o) {
        o.catalog(datasource);
    }
}
