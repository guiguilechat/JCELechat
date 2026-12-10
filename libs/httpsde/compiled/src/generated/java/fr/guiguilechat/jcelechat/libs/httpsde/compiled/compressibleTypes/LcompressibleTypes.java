package fr.guiguilechat.jcelechat.libs.httpsde.compiled.compressibleTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcompressibleTypes
    extends ACachedLinesFetcher<EcompressibleTypes>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/compressibleTypes.schema.json";

    public LcompressibleTypes(SDECatalog datasource) {
        super(EcompressibleTypes.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/compressibleTypes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
