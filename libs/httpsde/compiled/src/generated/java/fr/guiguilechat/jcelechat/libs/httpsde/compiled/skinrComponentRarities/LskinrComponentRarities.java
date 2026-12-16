package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponentRarities;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrComponentRarities
    extends IntegerIndexCache<EskinrComponentRarities>
{
    private final SDECatalog datasource;

    public LskinrComponentRarities(SDECatalog datasource) {
        super(EskinrComponentRarities.class);
        this.datasource = datasource;
    }

    protected int extractId(EskinrComponentRarities object) {
        return (object.rarityID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/skinrComponentRarities.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EskinrComponentRarities o) {
        o.catalog(datasource);
    }
}
