package fr.guiguilechat.jcelechat.libs.httpsde.compiled.bloodlines;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lbloodlines
    extends IntegerIndexCache<Ebloodlines>
{
    private final SDECatalog datasource;

    public Lbloodlines(SDECatalog datasource) {
        super(Ebloodlines.class);
        this.datasource = datasource;
    }

    protected int extractId(Ebloodlines object) {
        return (object.bloodlineID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/bloodlines.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Ebloodlines o) {
        o.catalog(datasource);
    }
}
