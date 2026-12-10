package fr.guiguilechat.jcelechat.libs.httpsde.compiled.shipTreeGroups;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LshipTreeGroups
    extends ACachedLinesFetcher<EshipTreeGroups>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/shipTreeGroups.schema.json";

    public LshipTreeGroups(SDECatalog datasource) {
        super(EshipTreeGroups.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/shipTreeGroups.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
