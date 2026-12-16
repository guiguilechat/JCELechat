package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeBonus;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LtypeBonus
    extends IntegerIndexCache<EtypeBonus>
{
    private final SDECatalog datasource;

    public LtypeBonus(SDECatalog datasource) {
        super(EtypeBonus.class);
        this.datasource = datasource;
    }

    protected int extractId(EtypeBonus object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/typeBonus.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EtypeBonus o) {
        o.catalog(datasource);
    }
}
