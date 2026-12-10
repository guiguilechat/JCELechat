package fr.guiguilechat.jcelechat.libs.httpsde.compiled.epicArcs;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LepicArcs
    extends ACachedLinesFetcher<EepicArcs>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/epicArcs.schema.json";

    public LepicArcs(SDECatalog datasource) {
        super(EepicArcs.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/epicArcs.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
