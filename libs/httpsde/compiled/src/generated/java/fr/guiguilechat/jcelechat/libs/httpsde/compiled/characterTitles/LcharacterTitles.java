package fr.guiguilechat.jcelechat.libs.httpsde.compiled.characterTitles;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcharacterTitles
    extends ACachedLinesFetcher<EcharacterTitles>
{
    private final SDECatalog datasource;

    public LcharacterTitles(SDECatalog datasource) {
        super(EcharacterTitles.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261211T110725Z/characterTitles.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EcharacterTitles o) {
        o.catalog(datasource);
    }
}
