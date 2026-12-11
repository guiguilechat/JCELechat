package fr.guiguilechat.jcelechat.libs.httpsde.compiled.contrabandTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcontrabandTypes
    extends IntegerIndexCache<EcontrabandTypes>
{
    private final SDECatalog datasource;

    public LcontrabandTypes(SDECatalog datasource) {
        super(EcontrabandTypes.class);
        this.datasource = datasource;
    }

    protected int extractId(EcontrabandTypes object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/contrabandTypes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EcontrabandTypes o) {
        o.catalog(datasource);
    }
}
