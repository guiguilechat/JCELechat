package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinMaterials;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinMaterials
    extends IntegerIndexCache<EskinMaterials>
{
    private final SDECatalog datasource;

    public LskinMaterials(SDECatalog datasource) {
        super(EskinMaterials.class);
        this.datasource = datasource;
    }

    protected int extractId(EskinMaterials object) {
        return (object.skinMaterialID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/skinMaterials.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EskinMaterials o) {
        o.catalog(datasource);
    }
}
