package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcCharacters;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LnpcCharacters
    extends ACachedLinesFetcher<EnpcCharacters>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/npcCharacters.schema.json";

    public LnpcCharacters(SDECatalog datasource) {
        super(EnpcCharacters.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/npcCharacters.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
