package fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lfactions
    extends ACachedLinesFetcher<Efactions>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/factions.schema.json";

    public Lfactions(SDECatalog datasource) {
        super(Efactions.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/factions.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
