package fr.guiguilechat.jcelechat.libs.httpsde.compiled.corporationActivities;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcorporationActivities
    extends IntegerIndexCache<EcorporationActivities>
{
    private final SDECatalog datasource;

    public LcorporationActivities(SDECatalog datasource) {
        super(EcorporationActivities.class);
        this.datasource = datasource;
    }

    protected int extractId(EcorporationActivities object) {
        return (object.activityID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/corporationActivities.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EcorporationActivities o) {
        o.catalog(datasource);
    }
}
