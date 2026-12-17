package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcStations;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LnpcStations
    extends IntegerIndexCache<EnpcStations>
{
    private final SDECatalog datasource;

    public LnpcStations(SDECatalog datasource) {
        super(EnpcStations.class);
        this.datasource = datasource;
    }

    protected int extractId(EnpcStations object) {
        return (object.stationID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/npcStations.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EnpcStations o) {
        o.catalog(datasource);
    }
}
