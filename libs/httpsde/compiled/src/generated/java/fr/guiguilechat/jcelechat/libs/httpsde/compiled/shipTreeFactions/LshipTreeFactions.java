package fr.guiguilechat.jcelechat.libs.httpsde.compiled.shipTreeFactions;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LshipTreeFactions
    extends ACachedLinesFetcher<EshipTreeFactions>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/shipTreeFactions.schema.json";

    public LshipTreeFactions(SDECatalog datasource) {
        super(EshipTreeFactions.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/shipTreeFactions.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
