package fr.guiguilechat.jcelechat.libs.httpsde.compiled.fighterAbilitiesByType;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LfighterAbilitiesByType
    extends ACachedLinesFetcher<EfighterAbilitiesByType>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/fighterAbilitiesByType.schema.json";

    public LfighterAbilitiesByType(SDECatalog datasource) {
        super(EfighterAbilitiesByType.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/fighterAbilitiesByType.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
