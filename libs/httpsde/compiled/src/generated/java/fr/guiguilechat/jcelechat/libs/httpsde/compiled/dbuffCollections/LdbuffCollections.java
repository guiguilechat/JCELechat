package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dbuffCollections;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LdbuffCollections
    extends ACachedLinesFetcher<EdbuffCollections>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/dbuffCollections.schema.json";

    public LdbuffCollections(SDECatalog datasource) {
        super(EdbuffCollections.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/dbuffCollections.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
