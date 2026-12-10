package fr.guiguilechat.jcelechat.libs.httpsde.compiled.expertSystems;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LexpertSystems
    extends ACachedLinesFetcher<EexpertSystems>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/expertSystems.schema.json";

    public LexpertSystems(SDECatalog datasource) {
        super(EexpertSystems.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/expertSystems.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
