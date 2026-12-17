package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeLists;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LtypeLists
    extends IntegerIndexCache<EtypeLists>
{
    private final SDECatalog datasource;

    public LtypeLists(SDECatalog datasource) {
        super(EtypeLists.class);
        this.datasource = datasource;
    }

    protected int extractId(EtypeLists object) {
        return (object.typeListID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/typeLists.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EtypeLists o) {
        o.catalog(datasource);
    }
}
