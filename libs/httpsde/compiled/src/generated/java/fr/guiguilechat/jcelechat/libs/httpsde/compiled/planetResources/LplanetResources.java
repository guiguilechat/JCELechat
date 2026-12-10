package fr.guiguilechat.jcelechat.libs.httpsde.compiled.planetResources;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LplanetResources
    extends ACachedLinesFetcher<EplanetResources>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/planetResources.schema.json";

    public LplanetResources(SDECatalog datasource) {
        super(EplanetResources.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/planetResources.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
