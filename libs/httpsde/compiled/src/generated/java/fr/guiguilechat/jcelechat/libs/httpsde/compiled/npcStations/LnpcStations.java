package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcStations;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LnpcStations
    extends ACachedLinesFetcher<EnpcStations>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/npcStations.schema.json";

    public LnpcStations(SDECatalog datasource) {
        super(EnpcStations.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/npcStations.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
