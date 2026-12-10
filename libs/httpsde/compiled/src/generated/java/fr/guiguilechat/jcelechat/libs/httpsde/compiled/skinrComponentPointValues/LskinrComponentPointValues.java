package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponentPointValues;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrComponentPointValues
    extends ACachedLinesFetcher<EskinrComponentPointValues>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/skinrComponentPointValues.schema.json";

    public LskinrComponentPointValues(SDECatalog datasource) {
        super(EskinrComponentPointValues.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/skinrComponentPointValues.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
