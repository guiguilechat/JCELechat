package fr.guiguilechat.jcelechat.libs.httpsde.compiled.ancestries;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lancestries
    extends ACachedLinesFetcher<Eancestries>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/ancestries.schema.json";

    public Lancestries(SDECatalog datasource) {
        super(Eancestries.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/ancestries.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
