package fr.guiguilechat.jcelechat.libs.httpsde.compiled.stationOperations;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LstationOperations
    extends IntegerIndexCache<EstationOperations>
{
    private final SDECatalog datasource;

    public LstationOperations(SDECatalog datasource) {
        super(EstationOperations.class);
        this.datasource = datasource;
    }

    protected int extractId(EstationOperations object) {
        return (object.operationID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/stationOperations.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EstationOperations o) {
        o.catalog(datasource);
    }
}
