package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeBonus;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LtypeBonus
    extends ACachedLinesFetcher<EtypeBonus>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/typeBonus.schema.json";

    public LtypeBonus(SDECatalog datasource) {
        super(EtypeBonus.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/typeBonus.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
