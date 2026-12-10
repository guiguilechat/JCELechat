package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skillPlans;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskillPlans
    extends ACachedLinesFetcher<EskillPlans>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/skillPlans.schema.json";

    public LskillPlans(SDECatalog datasource) {
        super(EskillPlans.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/skillPlans.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
