package fr.guiguilechat.jcelechat.libs.httpsde.compiled.marketGroups;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmarketGroups
    extends ACachedLinesFetcher<EmarketGroups>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/marketGroups.schema.json";

    public LmarketGroups(SDECatalog datasource) {
        super(EmarketGroups.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/marketGroups.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
