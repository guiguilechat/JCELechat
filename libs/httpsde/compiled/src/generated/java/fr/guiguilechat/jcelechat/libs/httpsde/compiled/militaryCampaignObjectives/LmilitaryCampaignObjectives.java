package fr.guiguilechat.jcelechat.libs.httpsde.compiled.militaryCampaignObjectives;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmilitaryCampaignObjectives
    extends ACachedLinesFetcher<EmilitaryCampaignObjectives>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/militaryCampaignObjectives.schema.json";

    public LmilitaryCampaignObjectives(SDECatalog datasource) {
        super(EmilitaryCampaignObjectives.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/militaryCampaignObjectives.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
