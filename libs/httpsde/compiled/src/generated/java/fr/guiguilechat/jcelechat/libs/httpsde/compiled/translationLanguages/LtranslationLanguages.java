package fr.guiguilechat.jcelechat.libs.httpsde.compiled.translationLanguages;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LtranslationLanguages
    extends ACachedLinesFetcher<EtranslationLanguages>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/translationLanguages.schema.json";

    public LtranslationLanguages(SDECatalog datasource) {
        super(EtranslationLanguages.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/translationLanguages.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
