package fr.guiguilechat.jcelechat.libs.httpsde.compiled.graphics;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lgraphics
    extends IntegerIndexCache<Egraphics>
{
    private final SDECatalog datasource;

    public Lgraphics(SDECatalog datasource) {
        super(Egraphics.class);
        this.datasource = datasource;
    }

    protected int extractId(Egraphics object) {
        return (object.graphicID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/graphics.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Egraphics o) {
        o.catalog(datasource);
    }
}
