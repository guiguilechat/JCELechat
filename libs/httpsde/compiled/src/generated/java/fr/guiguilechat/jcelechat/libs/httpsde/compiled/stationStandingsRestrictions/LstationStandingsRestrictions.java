package fr.guiguilechat.jcelechat.libs.httpsde.compiled.stationStandingsRestrictions;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LstationStandingsRestrictions
    extends IntegerIndexCache<EstationStandingsRestrictions>
{
    private final SDECatalog datasource;

    public LstationStandingsRestrictions(SDECatalog datasource) {
        super(EstationStandingsRestrictions.class);
        this.datasource = datasource;
    }

    protected int extractId(EstationStandingsRestrictions object) {
        return (object.id);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/stationStandingsRestrictions.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EstationStandingsRestrictions o) {
        o.catalog(datasource);
    }
}
