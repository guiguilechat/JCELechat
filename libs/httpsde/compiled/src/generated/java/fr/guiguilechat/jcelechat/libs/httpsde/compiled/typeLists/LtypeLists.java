package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeLists;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LtypeLists
    extends ACachedLinesFetcher<EtypeLists>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/typeLists.schema.json";

    public LtypeLists(SDECatalog datasource) {
        super(EtypeLists.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/typeLists.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
