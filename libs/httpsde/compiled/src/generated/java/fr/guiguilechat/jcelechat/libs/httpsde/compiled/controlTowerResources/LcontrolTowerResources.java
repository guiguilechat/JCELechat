package fr.guiguilechat.jcelechat.libs.httpsde.compiled.controlTowerResources;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcontrolTowerResources
    extends ACachedLinesFetcher<EcontrolTowerResources>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/controlTowerResources.schema.json";

    public LcontrolTowerResources(SDECatalog datasource) {
        super(EcontrolTowerResources.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/controlTowerResources.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
