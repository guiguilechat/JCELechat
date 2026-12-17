package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlotNames;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrSlotNames
    extends IntegerIndexCache<EskinrSlotNames>
{
    private final SDECatalog datasource;

    public LskinrSlotNames(SDECatalog datasource) {
        super(EskinrSlotNames.class);
        this.datasource = datasource;
    }

    protected int extractId(EskinrSlotNames object) {
        return (object.id);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/skinrSlotNames.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EskinrSlotNames o) {
        o.catalog(datasource);
    }
}
