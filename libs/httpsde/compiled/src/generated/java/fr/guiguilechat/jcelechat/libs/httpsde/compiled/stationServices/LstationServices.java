package fr.guiguilechat.jcelechat.libs.httpsde.compiled.stationServices;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LstationServices
    extends ACachedLinesFetcher<EstationServices>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/stationServices.schema.json";

    public LstationServices(SDECatalog datasource) {
        super(EstationServices.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/stationServices.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
