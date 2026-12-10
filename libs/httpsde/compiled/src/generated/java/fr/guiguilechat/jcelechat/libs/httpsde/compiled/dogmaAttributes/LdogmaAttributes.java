package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaAttributes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LdogmaAttributes
    extends ACachedLinesFetcher<EdogmaAttributes>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/dogmaAttributes.schema.json";

    public LdogmaAttributes(SDECatalog datasource) {
        super(EdogmaAttributes.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/dogmaAttributes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
