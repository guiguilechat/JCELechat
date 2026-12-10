package fr.guiguilechat.jcelechat.libs.httpsde.compiled.agentsInSpace;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LagentsInSpace
    extends ACachedLinesFetcher<EagentsInSpace>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/agentsInSpace.schema.json";

    public LagentsInSpace(SDECatalog datasource) {
        super(EagentsInSpace.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/agentsInSpace.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
