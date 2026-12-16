package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryInstallationTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LindustryInstallationTypes
    extends IntegerIndexCache<EindustryInstallationTypes>
{
    private final SDECatalog datasource;

    public LindustryInstallationTypes(SDECatalog datasource) {
        super(EindustryInstallationTypes.class);
        this.datasource = datasource;
    }

    protected int extractId(EindustryInstallationTypes object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/industryInstallationTypes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EindustryInstallationTypes o) {
        o.catalog(datasource);
    }
}
