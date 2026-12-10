package fr.guiguilechat.jcelechat.libs.httpsde.compiled.corporationRoles;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcorporationRoles
    extends ACachedLinesFetcher<EcorporationRoles>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/corporationRoles.schema.json";

    public LcorporationRoles(SDECatalog datasource) {
        super(EcorporationRoles.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/corporationRoles.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
