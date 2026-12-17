package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcCharacters;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LnpcCharacters
    extends IntegerIndexCache<EnpcCharacters>
{
    private final SDECatalog datasource;

    public LnpcCharacters(SDECatalog datasource) {
        super(EnpcCharacters.class);
        this.datasource = datasource;
    }

    protected int extractId(EnpcCharacters object) {
        return (object.characterID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/npcCharacters.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EnpcCharacters o) {
        o.catalog(datasource);
    }
}
