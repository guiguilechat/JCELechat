package fr.guiguilechat.jcelechat.libs.httpsde.compiled.metenoxMoonDrill;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmetenoxMoonDrill
    extends IntegerIndexCache<EmetenoxMoonDrill>
{
    private final SDECatalog datasource;

    public LmetenoxMoonDrill(SDECatalog datasource) {
        super(EmetenoxMoonDrill.class);
        this.datasource = datasource;
    }

    protected int extractId(EmetenoxMoonDrill object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/metenoxMoonDrill.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmetenoxMoonDrill o) {
        o.catalog(datasource);
    }
}
