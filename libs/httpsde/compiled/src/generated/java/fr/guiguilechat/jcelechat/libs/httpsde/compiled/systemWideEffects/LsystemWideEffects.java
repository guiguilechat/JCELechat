package fr.guiguilechat.jcelechat.libs.httpsde.compiled.systemWideEffects;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LsystemWideEffects
    extends ACachedLinesFetcher<EsystemWideEffects>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/systemWideEffects.schema.json";

    public LsystemWideEffects(SDECatalog datasource) {
        super(EsystemWideEffects.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/systemWideEffects.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
