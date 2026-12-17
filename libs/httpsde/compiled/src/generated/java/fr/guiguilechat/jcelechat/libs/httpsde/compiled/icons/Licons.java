package fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Licons
    extends IntegerIndexCache<Eicons>
{
    private final SDECatalog datasource;

    public Licons(SDECatalog datasource) {
        super(Eicons.class);
        this.datasource = datasource;
    }

    protected int extractId(Eicons object) {
        return (object.iconID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/icons.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Eicons o) {
        o.catalog(datasource);
    }
}
