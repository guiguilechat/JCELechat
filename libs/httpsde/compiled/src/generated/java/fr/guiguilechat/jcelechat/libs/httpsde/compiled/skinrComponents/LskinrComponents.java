package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponents;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrComponents
    extends IntegerIndexCache<EskinrComponents>
{
    private final SDECatalog datasource;

    public LskinrComponents(SDECatalog datasource) {
        super(EskinrComponents.class);
        this.datasource = datasource;
    }

    protected int extractId(EskinrComponents object) {
        return (object.componentID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/skinrComponents.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EskinrComponents o) {
        o.catalog(datasource);
    }
}
