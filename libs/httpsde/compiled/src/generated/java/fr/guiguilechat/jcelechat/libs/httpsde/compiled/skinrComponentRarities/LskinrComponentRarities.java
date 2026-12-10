package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponentRarities;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrComponentRarities
    extends ACachedLinesFetcher<EskinrComponentRarities>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/skinrComponentRarities.schema.json";

    public LskinrComponentRarities(SDECatalog datasource) {
        super(EskinrComponentRarities.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/skinrComponentRarities.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
