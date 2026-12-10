package fr.guiguilechat.jcelechat.libs.httpsde.compiled.stationStandingsRestrictions;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LstationStandingsRestrictions
    extends ACachedLinesFetcher<EstationStandingsRestrictions>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/stationStandingsRestrictions.schema.json";

    public LstationStandingsRestrictions(SDECatalog datasource) {
        super(EstationStandingsRestrictions.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/stationStandingsRestrictions.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
