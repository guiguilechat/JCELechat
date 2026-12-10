package fr.guiguilechat.jcelechat.libs.httpsde.compiled._sde;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class L_sde
    extends ACachedLinesFetcher<E_sde>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/_sde.schema.json";

    public L_sde(SDECatalog datasource) {
        super(E_sde.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/_sde.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
