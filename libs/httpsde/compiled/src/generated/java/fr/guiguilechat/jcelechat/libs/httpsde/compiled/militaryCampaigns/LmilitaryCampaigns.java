package fr.guiguilechat.jcelechat.libs.httpsde.compiled.militaryCampaigns;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.StringIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmilitaryCampaigns
    extends StringIndexCache<EmilitaryCampaigns>
{
    private final SDECatalog datasource;

    public LmilitaryCampaigns(SDECatalog datasource) {
        super(EmilitaryCampaigns.class);
        this.datasource = datasource;
    }

    protected String extractId(EmilitaryCampaigns object) {
        return (object.campaignID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/militaryCampaigns.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmilitaryCampaigns o) {
        o.catalog(datasource);
    }
}
