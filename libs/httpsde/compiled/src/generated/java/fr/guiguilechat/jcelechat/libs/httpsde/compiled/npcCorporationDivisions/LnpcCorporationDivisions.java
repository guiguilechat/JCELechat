package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcCorporationDivisions;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LnpcCorporationDivisions
    extends IntegerIndexCache<EnpcCorporationDivisions>
{
    private final SDECatalog datasource;

    public LnpcCorporationDivisions(SDECatalog datasource) {
        super(EnpcCorporationDivisions.class);
        this.datasource = datasource;
    }

    protected int extractId(EnpcCorporationDivisions object) {
        return (object.divisionID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/npcCorporationDivisions.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EnpcCorporationDivisions o) {
        o.catalog(datasource);
    }
}
