package fr.guiguilechat.jcelechat.libs.httpsde.compiled.linkWithShip;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LlinkWithShip
    extends ACachedLinesFetcher<ElinkWithShip>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/linkWithShip.schema.json";

    public LlinkWithShip(SDECatalog datasource) {
        super(ElinkWithShip.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/linkWithShip.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
