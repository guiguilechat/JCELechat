package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryAssemblyLines;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LindustryAssemblyLines
    extends ACachedLinesFetcher<EindustryAssemblyLines>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/industryAssemblyLines.schema.json";

    public LindustryAssemblyLines(SDECatalog datasource) {
        super(EindustryAssemblyLines.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/industryAssemblyLines.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
