package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeMaterials;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LtypeMaterials
    extends ACachedLinesFetcher<EtypeMaterials>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/typeMaterials.schema.json";

    public LtypeMaterials(SDECatalog datasource) {
        super(EtypeMaterials.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/typeMaterials.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
