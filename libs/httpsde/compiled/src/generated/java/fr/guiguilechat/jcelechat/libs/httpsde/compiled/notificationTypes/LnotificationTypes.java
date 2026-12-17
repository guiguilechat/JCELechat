package fr.guiguilechat.jcelechat.libs.httpsde.compiled.notificationTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LnotificationTypes
    extends IntegerIndexCache<EnotificationTypes>
{
    private final SDECatalog datasource;

    public LnotificationTypes(SDECatalog datasource) {
        super(EnotificationTypes.class);
        this.datasource = datasource;
    }

    protected int extractId(EnotificationTypes object) {
        return (object.notificationTypeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/notificationTypes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EnotificationTypes o) {
        o.catalog(datasource);
    }
}
