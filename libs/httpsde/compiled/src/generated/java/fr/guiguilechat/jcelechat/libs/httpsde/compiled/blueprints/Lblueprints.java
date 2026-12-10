package fr.guiguilechat.jcelechat.libs.httpsde.compiled.blueprints;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lblueprints
    extends ACachedLinesFetcher<Eblueprints>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/blueprints.schema.json";

    public Lblueprints(SDECatalog datasource) {
        super(Eblueprints.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/blueprints.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
