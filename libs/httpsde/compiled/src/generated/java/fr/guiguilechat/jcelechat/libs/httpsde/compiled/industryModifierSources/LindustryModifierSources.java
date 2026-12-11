package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryModifierSources;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LindustryModifierSources
    extends IntegerIndexCache<EindustryModifierSources>
{
    private final SDECatalog datasource;

    public LindustryModifierSources(SDECatalog datasource) {
        super(EindustryModifierSources.class);
        this.datasource = datasource;
    }

    protected int extractId(EindustryModifierSources object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/industryModifierSources.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EindustryModifierSources o) {
        o.catalog(datasource);
    }
}
