package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinLicenses;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinLicenses
    extends IntegerIndexCache<EskinLicenses>
{
    private final SDECatalog datasource;

    public LskinLicenses(SDECatalog datasource) {
        super(EskinLicenses.class);
        this.datasource = datasource;
    }

    protected int extractId(EskinLicenses object) {
        return (object.licenseTypeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/skinLicenses.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EskinLicenses o) {
        o.catalog(datasource);
    }
}
