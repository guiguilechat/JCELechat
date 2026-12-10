package fr.guiguilechat.jcelechat.libs.httpsde.compiled.stationOperations;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LstationOperations
    extends ACachedLinesFetcher<EstationOperations>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/stationOperations.schema.json";

    public LstationOperations(SDECatalog datasource) {
        super(EstationOperations.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/stationOperations.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
