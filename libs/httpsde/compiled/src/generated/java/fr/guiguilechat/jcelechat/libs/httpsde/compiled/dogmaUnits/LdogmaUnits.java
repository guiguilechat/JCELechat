package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaUnits;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LdogmaUnits
    extends IntegerIndexCache<EdogmaUnits>
{
    private final SDECatalog datasource;

    public LdogmaUnits(SDECatalog datasource) {
        super(EdogmaUnits.class);
        this.datasource = datasource;
    }

    protected int extractId(EdogmaUnits object) {
        return (object.unitID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/dogmaUnits.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EdogmaUnits o) {
        o.catalog(datasource);
    }
}
