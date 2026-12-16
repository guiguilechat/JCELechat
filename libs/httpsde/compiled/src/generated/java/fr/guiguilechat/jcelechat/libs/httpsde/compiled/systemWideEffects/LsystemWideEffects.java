package fr.guiguilechat.jcelechat.libs.httpsde.compiled.systemWideEffects;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LsystemWideEffects
    extends IntegerIndexCache<EsystemWideEffects>
{
    private final SDECatalog datasource;

    public LsystemWideEffects(SDECatalog datasource) {
        super(EsystemWideEffects.class);
        this.datasource = datasource;
    }

    protected int extractId(EsystemWideEffects object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/systemWideEffects.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EsystemWideEffects o) {
        o.catalog(datasource);
    }
}
