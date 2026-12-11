package fr.guiguilechat.jcelechat.libs.httpsde.compiled.corporationRoles;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcorporationRoles
    extends IntegerIndexCache<EcorporationRoles>
{
    private final SDECatalog datasource;

    public LcorporationRoles(SDECatalog datasource) {
        super(EcorporationRoles.class);
        this.datasource = datasource;
    }

    protected int extractId(EcorporationRoles object) {
        return (object.roleID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/corporationRoles.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EcorporationRoles o) {
        o.catalog(datasource);
    }
}
