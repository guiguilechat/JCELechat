package fr.guiguilechat.jcelechat.libs.httpsde.compiled.races;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lraces
    extends IntegerIndexCache<Eraces>
{
    private final SDECatalog datasource;

    public Lraces(SDECatalog datasource) {
        super(Eraces.class);
        this.datasource = datasource;
    }

    protected int extractId(Eraces object) {
        return (object.raceID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/races.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Eraces o) {
        o.catalog(datasource);
    }
}
