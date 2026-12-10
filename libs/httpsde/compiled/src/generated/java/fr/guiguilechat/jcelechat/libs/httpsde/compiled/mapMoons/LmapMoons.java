package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapMoons;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapMoons
    extends ACachedLinesFetcher<EmapMoons>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/mapMoons.schema.json";

    public LmapMoons(SDECatalog datasource) {
        super(EmapMoons.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/mapMoons.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
