package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponentPointValues;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrComponentPointValues
    extends IntegerIndexCache<EskinrComponentPointValues>
{
    private final SDECatalog datasource;

    public LskinrComponentPointValues(SDECatalog datasource) {
        super(EskinrComponentPointValues.class);
        this.datasource = datasource;
    }

    protected int extractId(EskinrComponentPointValues object) {
        return (object.categoryID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/skinrComponentPointValues.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EskinrComponentPointValues o) {
        o.catalog(datasource);
    }
}
