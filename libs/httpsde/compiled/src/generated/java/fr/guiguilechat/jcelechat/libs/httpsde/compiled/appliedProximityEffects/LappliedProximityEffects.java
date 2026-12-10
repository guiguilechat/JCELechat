package fr.guiguilechat.jcelechat.libs.httpsde.compiled.appliedProximityEffects;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LappliedProximityEffects
    extends ACachedLinesFetcher<EappliedProximityEffects>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/appliedProximityEffects.schema.json";

    public LappliedProximityEffects(SDECatalog datasource) {
        super(EappliedProximityEffects.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/appliedProximityEffects.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
