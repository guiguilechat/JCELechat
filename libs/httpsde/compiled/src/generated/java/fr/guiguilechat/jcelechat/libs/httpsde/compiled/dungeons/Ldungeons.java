package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dungeons;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Ldungeons
    extends ACachedLinesFetcher<Edungeons>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/dungeons.schema.json";

    public Ldungeons(SDECatalog datasource) {
        super(Edungeons.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/dungeons.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
