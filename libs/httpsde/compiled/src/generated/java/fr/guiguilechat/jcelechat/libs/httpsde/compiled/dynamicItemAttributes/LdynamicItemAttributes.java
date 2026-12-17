package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dynamicItemAttributes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LdynamicItemAttributes
    extends IntegerIndexCache<EdynamicItemAttributes>
{
    private final SDECatalog datasource;

    public LdynamicItemAttributes(SDECatalog datasource) {
        super(EdynamicItemAttributes.class);
        this.datasource = datasource;
    }

    protected int extractId(EdynamicItemAttributes object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/dynamicItemAttributes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EdynamicItemAttributes o) {
        o.catalog(datasource);
    }
}
