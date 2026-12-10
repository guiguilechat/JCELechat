package fr.guiguilechat.jcelechat.libs.httpsde.compiled.groups;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lgroups
    extends ACachedLinesFetcher<Egroups>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/groups.schema.json";

    public Lgroups(SDECatalog datasource) {
        super(Egroups.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/groups.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
