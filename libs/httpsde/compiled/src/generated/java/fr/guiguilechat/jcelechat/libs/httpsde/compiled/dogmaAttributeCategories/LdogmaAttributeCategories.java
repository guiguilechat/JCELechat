package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaAttributeCategories;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LdogmaAttributeCategories
    extends ACachedLinesFetcher<EdogmaAttributeCategories>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/dogmaAttributeCategories.schema.json";

    public LdogmaAttributeCategories(SDECatalog datasource) {
        super(EdogmaAttributeCategories.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/dogmaAttributeCategories.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
