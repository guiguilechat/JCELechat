package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryActivities;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LindustryActivities
    extends ACachedLinesFetcher<EindustryActivities>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/industryActivities.schema.json";

    public LindustryActivities(SDECatalog datasource) {
        super(EindustryActivities.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/industryActivities.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
