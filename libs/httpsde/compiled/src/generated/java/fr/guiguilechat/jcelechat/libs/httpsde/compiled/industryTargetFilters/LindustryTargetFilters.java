package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryTargetFilters;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LindustryTargetFilters
    extends IntegerIndexCache<EindustryTargetFilters>
{
    private final SDECatalog datasource;

    public LindustryTargetFilters(SDECatalog datasource) {
        super(EindustryTargetFilters.class);
        this.datasource = datasource;
    }

    protected int extractId(EindustryTargetFilters object) {
        return (object.targetFilterID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/industryTargetFilters.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EindustryTargetFilters o) {
        o.catalog(datasource);
    }
}
