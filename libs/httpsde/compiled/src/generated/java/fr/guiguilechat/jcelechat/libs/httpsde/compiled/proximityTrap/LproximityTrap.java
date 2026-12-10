package fr.guiguilechat.jcelechat.libs.httpsde.compiled.proximityTrap;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LproximityTrap
    extends ACachedLinesFetcher<EproximityTrap>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/proximityTrap.schema.json";

    public LproximityTrap(SDECatalog datasource) {
        super(EproximityTrap.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/proximityTrap.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
