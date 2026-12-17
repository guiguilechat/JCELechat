package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeDogma;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LtypeDogma
    extends IntegerIndexCache<EtypeDogma>
{
    private final SDECatalog datasource;

    public LtypeDogma(SDECatalog datasource) {
        super(EtypeDogma.class);
        this.datasource = datasource;
    }

    protected int extractId(EtypeDogma object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/typeDogma.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EtypeDogma o) {
        o.catalog(datasource);
    }
}
