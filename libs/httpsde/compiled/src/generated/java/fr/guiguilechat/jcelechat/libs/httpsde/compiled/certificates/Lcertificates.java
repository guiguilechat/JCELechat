package fr.guiguilechat.jcelechat.libs.httpsde.compiled.certificates;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lcertificates
    extends IntegerIndexCache<Ecertificates>
{
    private final SDECatalog datasource;

    public Lcertificates(SDECatalog datasource) {
        super(Ecertificates.class);
        this.datasource = datasource;
    }

    protected int extractId(Ecertificates object) {
        return (object.certificateID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/certificates.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Ecertificates o) {
        o.catalog(datasource);
    }
}
