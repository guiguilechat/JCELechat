package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeElements;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LtypeElements
    extends ACachedLinesFetcher<EtypeElements>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/typeElements.schema.json";

    public LtypeElements(SDECatalog datasource) {
        super(EtypeElements.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/typeElements.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
