package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mercenaryTacticalOperations;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmercenaryTacticalOperations
    extends ACachedLinesFetcher<EmercenaryTacticalOperations>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/mercenaryTacticalOperations.schema.json";

    public LmercenaryTacticalOperations(SDECatalog datasource) {
        super(EmercenaryTacticalOperations.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/mercenaryTacticalOperations.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
