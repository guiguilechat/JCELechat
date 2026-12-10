package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcCorporations;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LnpcCorporations
    extends ACachedLinesFetcher<EnpcCorporations>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/npcCorporations.schema.json";

    public LnpcCorporations(SDECatalog datasource) {
        super(EnpcCorporations.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/npcCorporations.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
