package fr.guiguilechat.jcelechat.libs.httpsde.compiled.schools;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lschools
    extends IntegerIndexCache<Eschools>
{
    private final SDECatalog datasource;

    public Lschools(SDECatalog datasource) {
        super(Eschools.class);
        this.datasource = datasource;
    }

    protected int extractId(Eschools object) {
        return (object.schoolID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/schools.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Eschools o) {
        o.catalog(datasource);
    }
}
