package fr.guiguilechat.jcelechat.libs.httpsde.compiled.appliedProximityEffects;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LappliedProximityEffects
    extends IntegerIndexCache<EappliedProximityEffects>
{
    private final SDECatalog datasource;

    public LappliedProximityEffects(SDECatalog datasource) {
        super(EappliedProximityEffects.class);
        this.datasource = datasource;
    }

    protected int extractId(EappliedProximityEffects object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/appliedProximityEffects.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EappliedProximityEffects o) {
        o.catalog(datasource);
    }
}
