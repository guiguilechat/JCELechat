package fr.guiguilechat.jcelechat.libs.httpsde.compiled.blueprints;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lblueprints
    extends IntegerIndexCache<Eblueprints>
{
    private final SDECatalog datasource;

    public Lblueprints(SDECatalog datasource) {
        super(Eblueprints.class);
        this.datasource = datasource;
    }

    protected int extractId(Eblueprints object) {
        return (object.blueprintTypeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/blueprints.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Eblueprints o) {
        o.catalog(datasource);
    }
}
