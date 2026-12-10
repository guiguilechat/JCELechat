package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryInstallationTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LindustryInstallationTypes
    extends ACachedLinesFetcher<EindustryInstallationTypes>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/industryInstallationTypes.schema.json";

    public LindustryInstallationTypes(SDECatalog datasource) {
        super(EindustryInstallationTypes.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/industryInstallationTypes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
