package fr.guiguilechat.jcelechat.libs.httpsde.compiled.militaryCampaignObjectives;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmilitaryCampaignObjectives
    extends ACachedLinesFetcher<EmilitaryCampaignObjectives>
{
    private final SDECatalog datasource;

    public LmilitaryCampaignObjectives(SDECatalog datasource) {
        super(EmilitaryCampaignObjectives.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/militaryCampaignObjectives.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmilitaryCampaignObjectives o) {
        o.catalog(datasource);
    }
}
