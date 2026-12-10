package fr.guiguilechat.jcelechat.libs.httpsde.compiled.metaGroups;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LmetaGroups
    extends ACachedLinesFetcher<EmetaGroups>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/metaGroups.schema.json";

    public LmetaGroups(SDECatalog datasource) {
        super(EmetaGroups.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/metaGroups.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
