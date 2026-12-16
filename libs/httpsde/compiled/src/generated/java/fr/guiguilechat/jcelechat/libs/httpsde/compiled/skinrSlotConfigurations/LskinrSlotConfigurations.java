package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlotConfigurations;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrSlotConfigurations
    extends IntegerIndexCache<EskinrSlotConfigurations>
{
    private final SDECatalog datasource;

    public LskinrSlotConfigurations(SDECatalog datasource) {
        super(EskinrSlotConfigurations.class);
        this.datasource = datasource;
    }

    protected int extractId(EskinrSlotConfigurations object) {
        return (object.id);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/skinrSlotConfigurations.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EskinrSlotConfigurations o) {
        o.catalog(datasource);
    }
}
