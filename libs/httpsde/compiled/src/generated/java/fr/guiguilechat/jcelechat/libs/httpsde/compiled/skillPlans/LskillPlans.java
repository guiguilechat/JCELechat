package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skillPlans;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskillPlans
    extends IntegerIndexCache<EskillPlans>
{
    private final SDECatalog datasource;

    public LskillPlans(SDECatalog datasource) {
        super(EskillPlans.class);
        this.datasource = datasource;
    }

    protected int extractId(EskillPlans object) {
        return (object.skillPlanID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/skillPlans.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EskillPlans o) {
        o.catalog(datasource);
    }
}
