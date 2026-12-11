package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dungeons;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Ldungeons
    extends IntegerIndexCache<Edungeons>
{
    private final SDECatalog datasource;

    public Ldungeons(SDECatalog datasource) {
        super(Edungeons.class);
        this.datasource = datasource;
    }

    protected int extractId(Edungeons object) {
        return (object.dungeonID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/dungeons.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Edungeons o) {
        o.catalog(datasource);
    }
}
