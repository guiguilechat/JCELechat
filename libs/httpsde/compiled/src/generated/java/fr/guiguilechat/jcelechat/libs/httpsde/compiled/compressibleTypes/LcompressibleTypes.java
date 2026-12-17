package fr.guiguilechat.jcelechat.libs.httpsde.compiled.compressibleTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcompressibleTypes
    extends IntegerIndexCache<EcompressibleTypes>
{
    private final SDECatalog datasource;

    public LcompressibleTypes(SDECatalog datasource) {
        super(EcompressibleTypes.class);
        this.datasource = datasource;
    }

    protected int extractId(EcompressibleTypes object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/compressibleTypes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EcompressibleTypes o) {
        o.catalog(datasource);
    }
}
