package fr.guiguilechat.jcelechat.libs.httpsde.compiled.types;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Ltypes
    extends ACachedLinesFetcher<Etypes>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/types.schema.json";

    public Ltypes(SDECatalog datasource) {
        super(Etypes.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/types.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
