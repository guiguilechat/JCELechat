package fr.guiguilechat.jcelechat.libs.httpsde.compiled.fighterAbilities;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LfighterAbilities
    extends IntegerIndexCache<EfighterAbilities>
{
    private final SDECatalog datasource;

    public LfighterAbilities(SDECatalog datasource) {
        super(EfighterAbilities.class);
        this.datasource = datasource;
    }

    protected int extractId(EfighterAbilities object) {
        return (object.fighterAbilityID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/fighterAbilities.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EfighterAbilities o) {
        o.catalog(datasource);
    }
}
