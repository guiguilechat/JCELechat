package fr.guiguilechat.jcelechat.libs.httpsde.compiled._schemaChangelog;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.LongIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class L_schemaChangelog
    extends LongIndexCache<E_schemaChangelog>
{
    private final SDECatalog datasource;

    public L_schemaChangelog(SDECatalog datasource) {
        super(E_schemaChangelog.class);
        this.datasource = datasource;
    }

    protected long extractId(E_schemaChangelog object) {
        return (object.afterBuildNumber);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/_schemaChangelog.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(E_schemaChangelog o) {
        o.catalog(datasource);
    }
}
