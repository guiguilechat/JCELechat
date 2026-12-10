package fr.guiguilechat.jcelechat.libs.httpsde.compiled.notificationTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LnotificationTypes
    extends ACachedLinesFetcher<EnotificationTypes>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/notificationTypes.schema.json";

    public LnotificationTypes(SDECatalog datasource) {
        super(EnotificationTypes.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/notificationTypes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
