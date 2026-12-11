package fr.guiguilechat.jcelechat.libs.httpsde.compiled.translationLanguages;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.StringIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LtranslationLanguages
    extends StringIndexCache<EtranslationLanguages>
{
    private final SDECatalog datasource;

    public LtranslationLanguages(SDECatalog datasource) {
        super(EtranslationLanguages.class);
        this.datasource = datasource;
    }

    protected String extractId(EtranslationLanguages object) {
        return (object.language);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/translationLanguages.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EtranslationLanguages o) {
        o.catalog(datasource);
    }
}
