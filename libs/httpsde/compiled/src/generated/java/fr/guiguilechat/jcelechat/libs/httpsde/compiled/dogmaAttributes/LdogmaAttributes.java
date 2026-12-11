package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaAttributes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LdogmaAttributes
    extends IntegerIndexCache<EdogmaAttributes>
{
    private final SDECatalog datasource;

    public LdogmaAttributes(SDECatalog datasource) {
        super(EdogmaAttributes.class);
        this.datasource = datasource;
    }

    protected int extractId(EdogmaAttributes object) {
        return (object.attributeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/dogmaAttributes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EdogmaAttributes o) {
        o.catalog(datasource);
    }
}
