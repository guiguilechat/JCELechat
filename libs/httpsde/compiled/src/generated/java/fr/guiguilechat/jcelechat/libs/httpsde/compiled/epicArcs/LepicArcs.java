package fr.guiguilechat.jcelechat.libs.httpsde.compiled.epicArcs;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LepicArcs
    extends IntegerIndexCache<EepicArcs>
{
    private final SDECatalog datasource;

    public LepicArcs(SDECatalog datasource) {
        super(EepicArcs.class);
        this.datasource = datasource;
    }

    protected int extractId(EepicArcs object) {
        return (object.epicArcID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/epicArcs.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EepicArcs o) {
        o.catalog(datasource);
    }
}
