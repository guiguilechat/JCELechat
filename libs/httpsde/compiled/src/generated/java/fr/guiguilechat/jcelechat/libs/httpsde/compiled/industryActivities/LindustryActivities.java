package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryActivities;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LindustryActivities
    extends IntegerIndexCache<EindustryActivities>
{
    private final SDECatalog datasource;

    public LindustryActivities(SDECatalog datasource) {
        super(EindustryActivities.class);
        this.datasource = datasource;
    }

    protected int extractId(EindustryActivities object) {
        return (object.activityID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/industryActivities.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EindustryActivities o) {
        o.catalog(datasource);
    }
}
