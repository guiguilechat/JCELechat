package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dbuffCollections;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LdbuffCollections
    extends IntegerIndexCache<EdbuffCollections>
{
    private final SDECatalog datasource;

    public LdbuffCollections(SDECatalog datasource) {
        super(EdbuffCollections.class);
        this.datasource = datasource;
    }

    protected int extractId(EdbuffCollections object) {
        return (object.dbuffCollectionID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/dbuffCollections.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EdbuffCollections o) {
        o.catalog(datasource);
    }
}
