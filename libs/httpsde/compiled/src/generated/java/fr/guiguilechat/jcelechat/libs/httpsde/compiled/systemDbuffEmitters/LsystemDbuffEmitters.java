package fr.guiguilechat.jcelechat.libs.httpsde.compiled.systemDbuffEmitters;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LsystemDbuffEmitters
    extends IntegerIndexCache<EsystemDbuffEmitters>
{
    private final SDECatalog datasource;

    public LsystemDbuffEmitters(SDECatalog datasource) {
        super(EsystemDbuffEmitters.class);
        this.datasource = datasource;
    }

    protected int extractId(EsystemDbuffEmitters object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/systemDbuffEmitters.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EsystemDbuffEmitters o) {
        o.catalog(datasource);
    }
}
