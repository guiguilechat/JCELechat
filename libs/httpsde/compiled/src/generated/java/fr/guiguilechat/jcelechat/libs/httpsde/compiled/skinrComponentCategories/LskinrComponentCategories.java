package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponentCategories;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrComponentCategories
    extends IntegerIndexCache<EskinrComponentCategories>
{
    private final SDECatalog datasource;

    public LskinrComponentCategories(SDECatalog datasource) {
        super(EskinrComponentCategories.class);
        this.datasource = datasource;
    }

    protected int extractId(EskinrComponentCategories object) {
        return (object.categoryID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/skinrComponentCategories.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EskinrComponentCategories o) {
        o.catalog(datasource);
    }
}
