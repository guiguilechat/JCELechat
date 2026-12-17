package fr.guiguilechat.jcelechat.libs.httpsde.compiled.shipTreeElements;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LshipTreeElements
    extends IntegerIndexCache<EshipTreeElements>
{
    private final SDECatalog datasource;

    public LshipTreeElements(SDECatalog datasource) {
        super(EshipTreeElements.class);
        this.datasource = datasource;
    }

    protected int extractId(EshipTreeElements object) {
        return (object.elementID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/shipTreeElements.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EshipTreeElements o) {
        o.catalog(datasource);
    }
}
