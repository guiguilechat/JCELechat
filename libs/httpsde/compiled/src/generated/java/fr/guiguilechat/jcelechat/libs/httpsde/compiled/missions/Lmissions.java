package fr.guiguilechat.jcelechat.libs.httpsde.compiled.missions;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lmissions
    extends ACachedLinesFetcher<Emissions>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/missions.schema.json";

    public Lmissions(SDECatalog datasource) {
        super(Emissions.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/missions.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
