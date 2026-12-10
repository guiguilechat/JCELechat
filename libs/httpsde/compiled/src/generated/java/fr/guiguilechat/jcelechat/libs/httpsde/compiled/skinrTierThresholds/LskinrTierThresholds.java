package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrTierThresholds;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrTierThresholds
    extends ACachedLinesFetcher<EskinrTierThresholds>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/skinrTierThresholds.schema.json";

    public LskinrTierThresholds(SDECatalog datasource) {
        super(EskinrTierThresholds.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/skinrTierThresholds.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
