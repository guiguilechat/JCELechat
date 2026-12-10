package fr.guiguilechat.jcelechat.libs.httpsde.compiled.fighterAbilities;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LfighterAbilities
    extends ACachedLinesFetcher<EfighterAbilities>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/fighterAbilities.schema.json";

    public LfighterAbilities(SDECatalog datasource) {
        super(EfighterAbilities.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/fighterAbilities.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
