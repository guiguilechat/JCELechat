package fr.guiguilechat.jcelechat.libs.httpsde.compiled.accountingEntryTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LaccountingEntryTypes
    extends IntegerIndexCache<EaccountingEntryTypes>
{
    private final SDECatalog datasource;

    public LaccountingEntryTypes(SDECatalog datasource) {
        super(EaccountingEntryTypes.class);
        this.datasource = datasource;
    }

    protected int extractId(EaccountingEntryTypes object) {
        return (object.accountingEntryTypeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/accountingEntryTypes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EaccountingEntryTypes o) {
        o.catalog(datasource);
    }
}
