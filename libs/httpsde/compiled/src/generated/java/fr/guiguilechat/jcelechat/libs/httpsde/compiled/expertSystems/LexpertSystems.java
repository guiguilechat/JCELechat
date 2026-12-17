package fr.guiguilechat.jcelechat.libs.httpsde.compiled.expertSystems;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LexpertSystems
    extends IntegerIndexCache<EexpertSystems>
{
    private final SDECatalog datasource;

    public LexpertSystems(SDECatalog datasource) {
        super(EexpertSystems.class);
        this.datasource = datasource;
    }

    protected int extractId(EexpertSystems object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/expertSystems.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EexpertSystems o) {
        o.catalog(datasource);
    }
}
