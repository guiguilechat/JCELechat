package fr.guiguilechat.jcelechat.libs.httpsde.compiled.agentTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LagentTypes
    extends IntegerIndexCache<EagentTypes>
{
    private final SDECatalog datasource;

    public LagentTypes(SDECatalog datasource) {
        super(EagentTypes.class);
        this.datasource = datasource;
    }

    protected int extractId(EagentTypes object) {
        return (object.agentTypeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/agentTypes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EagentTypes o) {
        o.catalog(datasource);
    }
}
