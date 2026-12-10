package fr.guiguilechat.jcelechat.libs.httpsde.compiled.certificates;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lcertificates
    extends ACachedLinesFetcher<Ecertificates>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/certificates.schema.json";

    public Lcertificates(SDECatalog datasource) {
        super(Ecertificates.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/certificates.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
