package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryTargetFilters;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LindustryTargetFilters
    extends ACachedLinesFetcher<EindustryTargetFilters>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/industryTargetFilters.schema.json";

    public LindustryTargetFilters(SDECatalog datasource) {
        super(EindustryTargetFilters.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/industryTargetFilters.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
