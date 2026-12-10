package fr.guiguilechat.jcelechat.libs.httpsde.compiled._schemaChangelog;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class L_schemaChangelog
    extends ACachedLinesFetcher<E_schemaChangelog>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/_schemaChangelog.schema.json";

    public L_schemaChangelog(SDECatalog datasource) {
        super(E_schemaChangelog.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/_schemaChangelog.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
