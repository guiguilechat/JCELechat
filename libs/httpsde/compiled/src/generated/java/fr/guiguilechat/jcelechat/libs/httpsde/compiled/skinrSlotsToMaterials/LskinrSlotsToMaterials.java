package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlotsToMaterials;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinrSlotsToMaterials
    extends ACachedLinesFetcher<EskinrSlotsToMaterials>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/skinrSlotsToMaterials.schema.json";

    public LskinrSlotsToMaterials(SDECatalog datasource) {
        super(EskinrSlotsToMaterials.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/skinrSlotsToMaterials.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
