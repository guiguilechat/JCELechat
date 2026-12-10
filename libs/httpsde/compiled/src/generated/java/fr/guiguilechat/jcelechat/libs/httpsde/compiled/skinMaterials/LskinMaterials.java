package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinMaterials;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinMaterials
    extends ACachedLinesFetcher<EskinMaterials>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/skinMaterials.schema.json";

    public LskinMaterials(SDECatalog datasource) {
        super(EskinMaterials.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/skinMaterials.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
