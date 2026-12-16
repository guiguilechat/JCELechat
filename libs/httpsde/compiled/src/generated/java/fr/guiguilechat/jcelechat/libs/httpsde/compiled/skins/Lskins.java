package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skins;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lskins
    extends IntegerIndexCache<Eskins>
{
    private final SDECatalog datasource;

    public Lskins(SDECatalog datasource) {
        super(Eskins.class);
        this.datasource = datasource;
    }

    protected int extractId(Eskins object) {
        return (object.skinID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/skins.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Eskins o) {
        o.catalog(datasource);
    }
}
