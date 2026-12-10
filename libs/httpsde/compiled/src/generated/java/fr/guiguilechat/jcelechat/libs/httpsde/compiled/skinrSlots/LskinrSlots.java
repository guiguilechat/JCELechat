package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlots;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrSlots
    extends ACachedLinesFetcher<EskinrSlots>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/skinrSlots.schema.json";

    public LskinrSlots(SDECatalog datasource) {
        super(EskinrSlots.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/skinrSlots.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
