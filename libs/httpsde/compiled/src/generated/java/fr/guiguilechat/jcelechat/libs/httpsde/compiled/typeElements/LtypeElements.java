package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeElements;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LtypeElements
    extends IntegerIndexCache<EtypeElements>
{
    private final SDECatalog datasource;

    public LtypeElements(SDECatalog datasource) {
        super(EtypeElements.class);
        this.datasource = datasource;
    }

    protected int extractId(EtypeElements object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/typeElements.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EtypeElements o) {
        o.catalog(datasource);
    }
}
