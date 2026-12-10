package fr.guiguilechat.jcelechat.libs.httpsde.compiled.freelanceJobSchemas;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LfreelanceJobSchemas
    extends ACachedLinesFetcher<EfreelanceJobSchemas>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/freelanceJobSchemas.schema.json";

    public LfreelanceJobSchemas(SDECatalog datasource) {
        super(EfreelanceJobSchemas.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/freelanceJobSchemas.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
