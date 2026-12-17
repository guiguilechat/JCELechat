package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaAttributeCategories;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LdogmaAttributeCategories
    extends IntegerIndexCache<EdogmaAttributeCategories>
{
    private final SDECatalog datasource;

    public LdogmaAttributeCategories(SDECatalog datasource) {
        super(EdogmaAttributeCategories.class);
        this.datasource = datasource;
    }

    protected int extractId(EdogmaAttributeCategories object) {
        return (object.categoryID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/dogmaAttributeCategories.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EdogmaAttributeCategories o) {
        o.catalog(datasource);
    }
}
