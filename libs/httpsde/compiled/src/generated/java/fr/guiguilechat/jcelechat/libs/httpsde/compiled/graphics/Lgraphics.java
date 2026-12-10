package fr.guiguilechat.jcelechat.libs.httpsde.compiled.graphics;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lgraphics
    extends ACachedLinesFetcher<Egraphics>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/graphics.schema.json";

    public Lgraphics(SDECatalog datasource) {
        super(Egraphics.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/graphics.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
