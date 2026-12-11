package fr.guiguilechat.jcelechat.libs.httpsde.compiled.groups;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lgroups
    extends IntegerIndexCache<Egroups>
{
    private final SDECatalog datasource;

    public Lgroups(SDECatalog datasource) {
        super(Egroups.class);
        this.datasource = datasource;
    }

    protected int extractId(Egroups object) {
        return (object.groupID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/groups.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Egroups o) {
        o.catalog(datasource);
    }
}
