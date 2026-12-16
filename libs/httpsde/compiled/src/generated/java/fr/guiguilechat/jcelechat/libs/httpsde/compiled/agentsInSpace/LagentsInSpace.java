package fr.guiguilechat.jcelechat.libs.httpsde.compiled.agentsInSpace;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LagentsInSpace
    extends IntegerIndexCache<EagentsInSpace>
{
    private final SDECatalog datasource;

    public LagentsInSpace(SDECatalog datasource) {
        super(EagentsInSpace.class);
        this.datasource = datasource;
    }

    protected int extractId(EagentsInSpace object) {
        return (object.agentID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/agentsInSpace.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EagentsInSpace o) {
        o.catalog(datasource);
    }
}
