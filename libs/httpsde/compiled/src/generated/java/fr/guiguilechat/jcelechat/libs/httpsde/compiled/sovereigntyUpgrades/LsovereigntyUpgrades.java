package fr.guiguilechat.jcelechat.libs.httpsde.compiled.sovereigntyUpgrades;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LsovereigntyUpgrades
    extends ACachedLinesFetcher<EsovereigntyUpgrades>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/sovereigntyUpgrades.schema.json";

    public LsovereigntyUpgrades(SDECatalog datasource) {
        super(EsovereigntyUpgrades.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/sovereigntyUpgrades.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
