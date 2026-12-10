package fr.guiguilechat.jcelechat.libs.httpsde.compiled._changes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class L_changes
    extends ACachedLinesFetcher<E_changes>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/_changes.schema.json";

    public L_changes(SDECatalog datasource) {
        super(E_changes.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/_changes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
