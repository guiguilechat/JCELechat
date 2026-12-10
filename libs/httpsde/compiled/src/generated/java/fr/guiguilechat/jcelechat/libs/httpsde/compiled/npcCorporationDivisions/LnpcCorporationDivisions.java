package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcCorporationDivisions;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LnpcCorporationDivisions
    extends ACachedLinesFetcher<EnpcCorporationDivisions>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/npcCorporationDivisions.schema.json";

    public LnpcCorporationDivisions(SDECatalog datasource) {
        super(EnpcCorporationDivisions.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/npcCorporationDivisions.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
