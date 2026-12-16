package fr.guiguilechat.jcelechat.libs.httpsde.compiled.militaryCampaignObjectives;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.StringIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmilitaryCampaignObjectives
    extends StringIndexCache<EmilitaryCampaignObjectives>
{
    private final SDECatalog datasource;

    public LmilitaryCampaignObjectives(SDECatalog datasource) {
        super(EmilitaryCampaignObjectives.class);
        this.datasource = datasource;
    }

    protected String extractId(EmilitaryCampaignObjectives object) {
        return (object.objectiveID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/militaryCampaignObjectives.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmilitaryCampaignObjectives o) {
        o.catalog(datasource);
    }
}
