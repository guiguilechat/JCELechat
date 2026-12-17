package fr.guiguilechat.jcelechat.libs.httpsde.compiled._changes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.StringIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class L_changes
    extends StringIndexCache<E_changes>
{
    private final SDECatalog datasource;

    public L_changes(SDECatalog datasource) {
        super(E_changes.class);
        this.datasource = datasource;
    }

    protected String extractId(E_changes object) {
        return (object.comparedWith);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/_changes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(E_changes o) {
        o.catalog(datasource);
    }
}
