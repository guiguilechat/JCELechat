package fr.guiguilechat.jcelechat.libs.httpsde.compiled.accountingEntryTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LaccountingEntryTypes
    extends ACachedLinesFetcher<EaccountingEntryTypes>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/accountingEntryTypes.schema.json";

    public LaccountingEntryTypes(SDECatalog datasource) {
        super(EaccountingEntryTypes.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/accountingEntryTypes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
