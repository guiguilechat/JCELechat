package fr.guiguilechat.jcelechat.libs.httpsde.compiled.archetypes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Larchetypes
    extends IntegerIndexCache<Earchetypes>
{
    private final SDECatalog datasource;

    public Larchetypes(SDECatalog datasource) {
        super(Earchetypes.class);
        this.datasource = datasource;
    }

    protected int extractId(Earchetypes object) {
        return (object.archetypeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/archetypes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Earchetypes o) {
        o.catalog(datasource);
    }
}
