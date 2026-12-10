package fr.guiguilechat.jcelechat.libs.httpsde.compiled.metenoxMoonDrill;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmetenoxMoonDrill
    extends ACachedLinesFetcher<EmetenoxMoonDrill>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/metenoxMoonDrill.schema.json";

    public LmetenoxMoonDrill(SDECatalog datasource) {
        super(EmetenoxMoonDrill.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/metenoxMoonDrill.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
