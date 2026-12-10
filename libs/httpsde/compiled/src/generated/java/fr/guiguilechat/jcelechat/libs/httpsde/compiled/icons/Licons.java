package fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Licons
    extends ACachedLinesFetcher<Eicons>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/icons.schema.json";

    public Licons(SDECatalog datasource) {
        super(Eicons.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/icons.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
