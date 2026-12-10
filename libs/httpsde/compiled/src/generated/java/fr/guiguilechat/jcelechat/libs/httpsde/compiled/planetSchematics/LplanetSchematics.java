package fr.guiguilechat.jcelechat.libs.httpsde.compiled.planetSchematics;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LplanetSchematics
    extends ACachedLinesFetcher<EplanetSchematics>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/planetSchematics.schema.json";

    public LplanetSchematics(SDECatalog datasource) {
        super(EplanetSchematics.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/planetSchematics.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
