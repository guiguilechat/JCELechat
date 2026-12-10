package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlotCategories;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrSlotCategories
    extends ACachedLinesFetcher<EskinrSlotCategories>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/skinrSlotCategories.schema.json";

    public LskinrSlotCategories(SDECatalog datasource) {
        super(EskinrSlotCategories.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/skinrSlotCategories.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
