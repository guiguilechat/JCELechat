package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcCorporations;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LnpcCorporations
    extends IntegerIndexCache<EnpcCorporations>
{
    private final SDECatalog datasource;

    public LnpcCorporations(SDECatalog datasource) {
        super(EnpcCorporations.class);
        this.datasource = datasource;
    }

    protected int extractId(EnpcCorporations object) {
        return (object.corporationID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/npcCorporations.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EnpcCorporations o) {
        o.catalog(datasource);
    }
}
