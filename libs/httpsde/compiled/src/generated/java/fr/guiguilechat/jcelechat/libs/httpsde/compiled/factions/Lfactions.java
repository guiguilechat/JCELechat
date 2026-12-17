package fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lfactions
    extends IntegerIndexCache<Efactions>
{
    private final SDECatalog datasource;

    public Lfactions(SDECatalog datasource) {
        super(Efactions.class);
        this.datasource = datasource;
    }

    protected int extractId(Efactions object) {
        return (object.factionID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/factions.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Efactions o) {
        o.catalog(datasource);
    }
}
