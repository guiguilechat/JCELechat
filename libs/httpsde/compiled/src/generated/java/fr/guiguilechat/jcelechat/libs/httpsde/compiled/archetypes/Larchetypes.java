package fr.guiguilechat.jcelechat.libs.httpsde.compiled.archetypes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Larchetypes
    extends ACachedLinesFetcher<Earchetypes>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/archetypes.schema.json";

    public Larchetypes(SDECatalog datasource) {
        super(Earchetypes.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/archetypes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
