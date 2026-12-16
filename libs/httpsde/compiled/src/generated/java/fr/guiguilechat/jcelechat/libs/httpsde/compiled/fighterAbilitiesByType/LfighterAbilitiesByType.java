package fr.guiguilechat.jcelechat.libs.httpsde.compiled.fighterAbilitiesByType;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LfighterAbilitiesByType
    extends IntegerIndexCache<EfighterAbilitiesByType>
{
    private final SDECatalog datasource;

    public LfighterAbilitiesByType(SDECatalog datasource) {
        super(EfighterAbilitiesByType.class);
        this.datasource = datasource;
    }

    protected int extractId(EfighterAbilitiesByType object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/fighterAbilitiesByType.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EfighterAbilitiesByType o) {
        o.catalog(datasource);
    }
}
