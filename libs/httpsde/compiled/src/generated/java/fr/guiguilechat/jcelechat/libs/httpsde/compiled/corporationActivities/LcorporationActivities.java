package fr.guiguilechat.jcelechat.libs.httpsde.compiled.corporationActivities;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcorporationActivities
    extends ACachedLinesFetcher<EcorporationActivities>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/corporationActivities.schema.json";

    public LcorporationActivities(SDECatalog datasource) {
        super(EcorporationActivities.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/corporationActivities.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
