package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapStars;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapStars
    extends ACachedLinesFetcher<EmapStars>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/mapStars.schema.json";

    public LmapStars(SDECatalog datasource) {
        super(EmapStars.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/mapStars.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
