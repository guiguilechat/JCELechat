package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skins;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lskins
    extends ACachedLinesFetcher<Eskins>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/skins.schema.json";

    public Lskins(SDECatalog datasource) {
        super(Eskins.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/skins.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
