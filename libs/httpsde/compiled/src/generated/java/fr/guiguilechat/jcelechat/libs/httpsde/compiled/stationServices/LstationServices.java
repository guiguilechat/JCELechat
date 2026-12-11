package fr.guiguilechat.jcelechat.libs.httpsde.compiled.stationServices;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LstationServices
    extends IntegerIndexCache<EstationServices>
{
    private final SDECatalog datasource;

    public LstationServices(SDECatalog datasource) {
        super(EstationServices.class);
        this.datasource = datasource;
    }

    protected int extractId(EstationServices object) {
        return (object.serviceID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/stationServices.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EstationServices o) {
        o.catalog(datasource);
    }
}
