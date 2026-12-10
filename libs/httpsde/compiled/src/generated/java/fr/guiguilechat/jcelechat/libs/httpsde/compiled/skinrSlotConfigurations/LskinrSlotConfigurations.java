package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlotConfigurations;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrSlotConfigurations
    extends ACachedLinesFetcher<EskinrSlotConfigurations>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/skinrSlotConfigurations.schema.json";

    public LskinrSlotConfigurations(SDECatalog datasource) {
        super(EskinrSlotConfigurations.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/skinrSlotConfigurations.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
