package fr.guiguilechat.jcelechat.libs.httpsde.compiled.races;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lraces
    extends ACachedLinesFetcher<Eraces>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/races.schema.json";

    public Lraces(SDECatalog datasource) {
        super(Eraces.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/races.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
