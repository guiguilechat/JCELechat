package fr.guiguilechat.jcelechat.libs.httpsde.compiled.linkWithShip;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LlinkWithShip
    extends IntegerIndexCache<ElinkWithShip>
{
    private final SDECatalog datasource;

    public LlinkWithShip(SDECatalog datasource) {
        super(ElinkWithShip.class);
        this.datasource = datasource;
    }

    protected int extractId(ElinkWithShip object) {
        return (object.typeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/linkWithShip.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(ElinkWithShip o) {
        o.catalog(datasource);
    }
}
