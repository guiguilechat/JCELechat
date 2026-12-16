package fr.guiguilechat.jcelechat.libs.httpsde.compiled.categories;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lcategories
    extends IntegerIndexCache<Ecategories>
{
    private final SDECatalog datasource;

    public Lcategories(SDECatalog datasource) {
        super(Ecategories.class);
        this.datasource = datasource;
    }

    protected int extractId(Ecategories object) {
        return (object.categoryID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/categories.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Ecategories o) {
        o.catalog(datasource);
    }
}
