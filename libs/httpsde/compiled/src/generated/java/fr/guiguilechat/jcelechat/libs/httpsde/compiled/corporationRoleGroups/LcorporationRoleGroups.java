package fr.guiguilechat.jcelechat.libs.httpsde.compiled.corporationRoleGroups;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcorporationRoleGroups
    extends IntegerIndexCache<EcorporationRoleGroups>
{
    private final SDECatalog datasource;

    public LcorporationRoleGroups(SDECatalog datasource) {
        super(EcorporationRoleGroups.class);
        this.datasource = datasource;
    }

    protected int extractId(EcorporationRoleGroups object) {
        return (object.roleGroupID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/corporationRoleGroups.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EcorporationRoleGroups o) {
        o.catalog(datasource);
    }
}
