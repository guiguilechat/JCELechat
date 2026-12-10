package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlotNames;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrSlotNames
    extends ACachedLinesFetcher<EskinrSlotNames>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/skinrSlotNames.schema.json";

    public LskinrSlotNames(SDECatalog datasource) {
        super(EskinrSlotNames.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/skinrSlotNames.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
