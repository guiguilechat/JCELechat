package fr.guiguilechat.jcelechat.libs.httpsde.compiled.characterAttributes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcharacterAttributes
    extends IntegerIndexCache<EcharacterAttributes>
{
    private final SDECatalog datasource;

    public LcharacterAttributes(SDECatalog datasource) {
        super(EcharacterAttributes.class);
        this.datasource = datasource;
    }

    protected int extractId(EcharacterAttributes object) {
        return (object.attributeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/characterAttributes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EcharacterAttributes o) {
        o.catalog(datasource);
    }
}
