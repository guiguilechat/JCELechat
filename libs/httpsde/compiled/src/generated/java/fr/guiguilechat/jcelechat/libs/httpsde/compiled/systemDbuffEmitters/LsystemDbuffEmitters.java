package fr.guiguilechat.jcelechat.libs.httpsde.compiled.systemDbuffEmitters;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LsystemDbuffEmitters
    extends ACachedLinesFetcher<EsystemDbuffEmitters>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/systemDbuffEmitters.schema.json";

    public LsystemDbuffEmitters(SDECatalog datasource) {
        super(EsystemDbuffEmitters.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/systemDbuffEmitters.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
