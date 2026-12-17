package fr.guiguilechat.jcelechat.libs.httpsde.compiled.controlTowerResources;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcontrolTowerResources
    extends IntegerIndexCache<EcontrolTowerResources>
{
    private final SDECatalog datasource;

    public LcontrolTowerResources(SDECatalog datasource) {
        super(EcontrolTowerResources.class);
        this.datasource = datasource;
    }

    protected int extractId(EcontrolTowerResources object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/controlTowerResources.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EcontrolTowerResources o) {
        o.catalog(datasource);
    }
}
