package fr.guiguilechat.jcelechat.libs.httpsde.compiled.masteries;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lmasteries
    extends IntegerIndexCache<Emasteries>
{
    private final SDECatalog datasource;

    public Lmasteries(SDECatalog datasource) {
        super(Emasteries.class);
        this.datasource = datasource;
    }

    protected int extractId(Emasteries object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/masteries.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Emasteries o) {
        o.catalog(datasource);
    }
}
