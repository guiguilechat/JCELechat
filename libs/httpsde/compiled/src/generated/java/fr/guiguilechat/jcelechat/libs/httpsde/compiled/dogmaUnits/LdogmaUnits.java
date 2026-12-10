package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaUnits;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LdogmaUnits
    extends ACachedLinesFetcher<EdogmaUnits>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/dogmaUnits.schema.json";

    public LdogmaUnits(SDECatalog datasource) {
        super(EdogmaUnits.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/dogmaUnits.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
