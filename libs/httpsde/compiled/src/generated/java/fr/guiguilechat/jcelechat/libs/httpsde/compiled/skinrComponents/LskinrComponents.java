package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponents;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrComponents
    extends ACachedLinesFetcher<EskinrComponents>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/skinrComponents.schema.json";

    public LskinrComponents(SDECatalog datasource) {
        super(EskinrComponents.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/skinrComponents.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
