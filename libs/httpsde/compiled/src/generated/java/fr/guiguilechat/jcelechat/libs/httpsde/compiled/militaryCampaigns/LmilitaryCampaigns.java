package fr.guiguilechat.jcelechat.libs.httpsde.compiled.militaryCampaigns;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmilitaryCampaigns
    extends ACachedLinesFetcher<EmilitaryCampaigns>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/militaryCampaigns.schema.json";

    public LmilitaryCampaigns(SDECatalog datasource) {
        super(EmilitaryCampaigns.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/militaryCampaigns.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
