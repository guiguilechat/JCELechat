package fr.guiguilechat.jcelechat.libs.httpsde.compiled.agentTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LagentTypes
    extends ACachedLinesFetcher<EagentTypes>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/agentTypes.schema.json";

    public LagentTypes(SDECatalog datasource) {
        super(EagentTypes.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/agentTypes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
