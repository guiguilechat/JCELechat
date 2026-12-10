package fr.guiguilechat.jcelechat.libs.httpsde.compiled.schools;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lschools
    extends ACachedLinesFetcher<Eschools>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/schools.schema.json";

    public Lschools(SDECatalog datasource) {
        super(Eschools.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/schools.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
