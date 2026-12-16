package fr.guiguilechat.jcelechat.libs.httpsde.compiled.schoolMap;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LschoolMap
    extends IntegerIndexCache<EschoolMap>
{
    private final SDECatalog datasource;

    public LschoolMap(SDECatalog datasource) {
        super(EschoolMap.class);
        this.datasource = datasource;
    }

    protected int extractId(EschoolMap object) {
        return (object.schoolMapID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/schoolMap.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EschoolMap o) {
        o.catalog(datasource);
    }
}
