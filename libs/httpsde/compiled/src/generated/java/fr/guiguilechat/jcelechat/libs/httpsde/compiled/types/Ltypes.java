package fr.guiguilechat.jcelechat.libs.httpsde.compiled.types;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Ltypes
    extends IntegerIndexCache<Etypes>
{
    private final SDECatalog datasource;

    public Ltypes(SDECatalog datasource) {
        super(Etypes.class);
        this.datasource = datasource;
    }

    protected int extractId(Etypes object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/types.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Etypes o) {
        o.catalog(datasource);
    }
}
