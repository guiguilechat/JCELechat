package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlotsToMaterials;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrSlotsToMaterials
    extends IntegerIndexCache<EskinrSlotsToMaterials>
{
    private final SDECatalog datasource;

    public LskinrSlotsToMaterials(SDECatalog datasource) {
        super(EskinrSlotsToMaterials.class);
        this.datasource = datasource;
    }

    protected int extractId(EskinrSlotsToMaterials object) {
        return (object.factionID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/skinrSlotsToMaterials.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EskinrSlotsToMaterials o) {
        o.catalog(datasource);
    }
}
