package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeMaterials;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LtypeMaterials
    extends IntegerIndexCache<EtypeMaterials>
{
    private final SDECatalog datasource;

    public LtypeMaterials(SDECatalog datasource) {
        super(EtypeMaterials.class);
        this.datasource = datasource;
    }

    protected int extractId(EtypeMaterials object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/typeMaterials.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EtypeMaterials o) {
        o.catalog(datasource);
    }
}
