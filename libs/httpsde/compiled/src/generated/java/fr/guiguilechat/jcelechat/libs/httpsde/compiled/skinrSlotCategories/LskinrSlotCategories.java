package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlotCategories;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrSlotCategories
    extends IntegerIndexCache<EskinrSlotCategories>
{
    private final SDECatalog datasource;

    public LskinrSlotCategories(SDECatalog datasource) {
        super(EskinrSlotCategories.class);
        this.datasource = datasource;
    }

    protected int extractId(EskinrSlotCategories object) {
        return (object.categoryID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/skinrSlotCategories.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EskinrSlotCategories o) {
        o.catalog(datasource);
    }
}
