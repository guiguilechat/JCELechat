package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSecondarySuns;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapSecondarySuns
    extends IntegerIndexCache<EmapSecondarySuns>
{
    private final SDECatalog datasource;

    public LmapSecondarySuns(SDECatalog datasource) {
        super(EmapSecondarySuns.class);
        this.datasource = datasource;
    }

    protected int extractId(EmapSecondarySuns object) {
        return (object.sunID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/mapSecondarySuns.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EmapSecondarySuns o) {
        o.catalog(datasource);
    }
}
