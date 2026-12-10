package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSecondarySuns;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmapSecondarySuns
    extends ACachedLinesFetcher<EmapSecondarySuns>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/mapSecondarySuns.schema.json";

    public LmapSecondarySuns(SDECatalog datasource) {
        super(EmapSecondarySuns.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/mapSecondarySuns.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
