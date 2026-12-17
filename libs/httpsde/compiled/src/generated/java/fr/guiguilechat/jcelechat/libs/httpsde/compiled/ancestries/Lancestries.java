package fr.guiguilechat.jcelechat.libs.httpsde.compiled.ancestries;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lancestries
    extends IntegerIndexCache<Eancestries>
{
    private final SDECatalog datasource;

    public Lancestries(SDECatalog datasource) {
        super(Eancestries.class);
        this.datasource = datasource;
    }

    protected int extractId(Eancestries object) {
        return (object.ancestryID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/ancestries.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Eancestries o) {
        o.catalog(datasource);
    }
}
