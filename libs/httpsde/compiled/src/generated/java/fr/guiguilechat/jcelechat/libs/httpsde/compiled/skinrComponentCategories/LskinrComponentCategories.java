package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponentCategories;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrComponentCategories
    extends ACachedLinesFetcher<EskinrComponentCategories>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/skinrComponentCategories.schema.json";

    public LskinrComponentCategories(SDECatalog datasource) {
        super(EskinrComponentCategories.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/skinrComponentCategories.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
