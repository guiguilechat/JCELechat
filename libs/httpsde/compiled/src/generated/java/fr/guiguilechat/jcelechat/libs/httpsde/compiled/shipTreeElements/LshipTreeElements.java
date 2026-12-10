package fr.guiguilechat.jcelechat.libs.httpsde.compiled.shipTreeElements;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LshipTreeElements
    extends ACachedLinesFetcher<EshipTreeElements>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/shipTreeElements.schema.json";

    public LshipTreeElements(SDECatalog datasource) {
        super(EshipTreeElements.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/shipTreeElements.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
