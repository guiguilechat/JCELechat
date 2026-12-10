package fr.guiguilechat.jcelechat.libs.httpsde.compiled.corporationRoleGroups;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcorporationRoleGroups
    extends ACachedLinesFetcher<EcorporationRoleGroups>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/corporationRoleGroups.schema.json";

    public LcorporationRoleGroups(SDECatalog datasource) {
        super(EcorporationRoleGroups.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/corporationRoleGroups.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
