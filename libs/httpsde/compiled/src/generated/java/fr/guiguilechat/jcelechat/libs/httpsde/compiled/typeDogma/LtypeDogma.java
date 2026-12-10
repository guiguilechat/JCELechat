package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeDogma;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LtypeDogma
    extends ACachedLinesFetcher<EtypeDogma>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/typeDogma.schema.json";

    public LtypeDogma(SDECatalog datasource) {
        super(EtypeDogma.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/typeDogma.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
