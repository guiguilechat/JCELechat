package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlots;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrSlots
    extends IntegerIndexCache<EskinrSlots>
{
    private final SDECatalog datasource;

    public LskinrSlots(SDECatalog datasource) {
        super(EskinrSlots.class);
        this.datasource = datasource;
    }

    protected int extractId(EskinrSlots object) {
        return (object.slotID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/skinrSlots.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EskinrSlots o) {
        o.catalog(datasource);
    }
}
