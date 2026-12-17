package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrTierThresholds;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrTierThresholds
    extends IntegerIndexCache<EskinrTierThresholds>
{
    private final SDECatalog datasource;

    public LskinrTierThresholds(SDECatalog datasource) {
        super(EskinrTierThresholds.class);
        this.datasource = datasource;
    }

    protected int extractId(EskinrTierThresholds object) {
        return (object.infoBubbleGroupID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/skinrTierThresholds.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EskinrTierThresholds o) {
        o.catalog(datasource);
    }
}
