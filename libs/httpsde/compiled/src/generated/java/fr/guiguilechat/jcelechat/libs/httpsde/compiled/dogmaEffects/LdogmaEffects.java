package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaEffects;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LdogmaEffects
    extends IntegerIndexCache<EdogmaEffects>
{
    private final SDECatalog datasource;

    public LdogmaEffects(SDECatalog datasource) {
        super(EdogmaEffects.class);
        this.datasource = datasource;
    }

    protected int extractId(EdogmaEffects object) {
        return (object.effectID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/dogmaEffects.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EdogmaEffects o) {
        o.catalog(datasource);
    }
}
