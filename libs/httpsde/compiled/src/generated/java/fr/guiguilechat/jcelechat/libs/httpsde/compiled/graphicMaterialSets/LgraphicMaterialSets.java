package fr.guiguilechat.jcelechat.libs.httpsde.compiled.graphicMaterialSets;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LgraphicMaterialSets
    extends IntegerIndexCache<EgraphicMaterialSets>
{
    private final SDECatalog datasource;

    public LgraphicMaterialSets(SDECatalog datasource) {
        super(EgraphicMaterialSets.class);
        this.datasource = datasource;
    }

    protected int extractId(EgraphicMaterialSets object) {
        return (object.materialSetID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/graphicMaterialSets.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EgraphicMaterialSets o) {
        o.catalog(datasource);
    }
}
