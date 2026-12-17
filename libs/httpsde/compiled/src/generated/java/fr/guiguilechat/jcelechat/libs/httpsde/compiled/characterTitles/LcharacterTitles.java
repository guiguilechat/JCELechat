package fr.guiguilechat.jcelechat.libs.httpsde.compiled.characterTitles;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.StringIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcharacterTitles
    extends StringIndexCache<EcharacterTitles>
{
    private final SDECatalog datasource;

    public LcharacterTitles(SDECatalog datasource) {
        super(EcharacterTitles.class);
        this.datasource = datasource;
    }

    protected String extractId(EcharacterTitles object) {
        return (object.titleID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/characterTitles.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EcharacterTitles o) {
        o.catalog(datasource);
    }
}
