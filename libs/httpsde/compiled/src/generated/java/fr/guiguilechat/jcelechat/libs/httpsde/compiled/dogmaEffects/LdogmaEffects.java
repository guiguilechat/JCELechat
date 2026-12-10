package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaEffects;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LdogmaEffects
    extends ACachedLinesFetcher<EdogmaEffects>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/dogmaEffects.schema.json";

    public LdogmaEffects(SDECatalog datasource) {
        super(EdogmaEffects.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/dogmaEffects.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
