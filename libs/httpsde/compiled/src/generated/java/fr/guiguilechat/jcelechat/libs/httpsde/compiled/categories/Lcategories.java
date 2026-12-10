package fr.guiguilechat.jcelechat.libs.httpsde.compiled.categories;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lcategories
    extends ACachedLinesFetcher<Ecategories>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/categories.schema.json";

    public Lcategories(SDECatalog datasource) {
        super(Ecategories.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/categories.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
