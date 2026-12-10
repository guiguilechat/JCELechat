package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryModifierSources;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LindustryModifierSources
    extends ACachedLinesFetcher<EindustryModifierSources>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/industryModifierSources.schema.json";

    public LindustryModifierSources(SDECatalog datasource) {
        super(EindustryModifierSources.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/industryModifierSources.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
