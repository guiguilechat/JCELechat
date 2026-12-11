package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mercenaryTacticalOperations;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmercenaryTacticalOperations
    extends IntegerIndexCache<EmercenaryTacticalOperations>
{
    private final SDECatalog datasource;

    public LmercenaryTacticalOperations(SDECatalog datasource) {
        super(EmercenaryTacticalOperations.class);
        this.datasource = datasource;
    }

    protected int extractId(EmercenaryTacticalOperations object) {
        return (object.dungeonID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/mercenaryTacticalOperations.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmercenaryTacticalOperations o) {
        o.catalog(datasource);
    }
}
