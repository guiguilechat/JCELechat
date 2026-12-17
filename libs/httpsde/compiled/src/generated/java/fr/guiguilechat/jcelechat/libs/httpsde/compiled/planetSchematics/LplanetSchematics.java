package fr.guiguilechat.jcelechat.libs.httpsde.compiled.planetSchematics;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LplanetSchematics
    extends IntegerIndexCache<EplanetSchematics>
{
    private final SDECatalog datasource;

    public LplanetSchematics(SDECatalog datasource) {
        super(EplanetSchematics.class);
        this.datasource = datasource;
    }

    protected int extractId(EplanetSchematics object) {
        return (object.schematicID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/planetSchematics.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EplanetSchematics o) {
        o.catalog(datasource);
    }
}
