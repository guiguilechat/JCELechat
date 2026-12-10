package fr.guiguilechat.jcelechat.libs.httpsde.compiled.bloodlines;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Lbloodlines
    extends ACachedLinesFetcher<Ebloodlines>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/bloodlines.schema.json";

    public Lbloodlines(SDECatalog datasource) {
        super(Ebloodlines.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/bloodlines.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
