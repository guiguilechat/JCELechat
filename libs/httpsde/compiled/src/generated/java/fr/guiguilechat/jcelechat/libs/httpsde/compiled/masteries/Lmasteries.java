package fr.guiguilechat.jcelechat.libs.httpsde.compiled.masteries;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lmasteries
    extends ACachedLinesFetcher<Emasteries>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/masteries.schema.json";

    public Lmasteries(SDECatalog datasource) {
        super(Emasteries.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/masteries.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
