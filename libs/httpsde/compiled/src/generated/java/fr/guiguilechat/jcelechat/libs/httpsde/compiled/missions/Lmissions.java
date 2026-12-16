package fr.guiguilechat.jcelechat.libs.httpsde.compiled.missions;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lmissions
    extends IntegerIndexCache<Emissions>
{
    private final SDECatalog datasource;

    public Lmissions(SDECatalog datasource) {
        super(Emissions.class);
        this.datasource = datasource;
    }

    protected int extractId(Emissions object) {
        return (object.missionID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/missions.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Emissions o) {
        o.catalog(datasource);
    }
}
