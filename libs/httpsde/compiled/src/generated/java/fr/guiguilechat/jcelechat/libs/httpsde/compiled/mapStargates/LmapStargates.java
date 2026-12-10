package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapStargates;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapStargates
    extends ACachedLinesFetcher<EmapStargates>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/mapStargates.schema.json";

    public LmapStargates(SDECatalog datasource) {
        super(EmapStargates.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/mapStargates.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
