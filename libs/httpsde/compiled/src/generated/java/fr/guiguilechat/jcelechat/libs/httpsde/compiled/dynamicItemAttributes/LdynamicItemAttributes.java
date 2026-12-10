package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dynamicItemAttributes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LdynamicItemAttributes
    extends ACachedLinesFetcher<EdynamicItemAttributes>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/dynamicItemAttributes.schema.json";

    public LdynamicItemAttributes(SDECatalog datasource) {
        super(EdynamicItemAttributes.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/dynamicItemAttributes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
