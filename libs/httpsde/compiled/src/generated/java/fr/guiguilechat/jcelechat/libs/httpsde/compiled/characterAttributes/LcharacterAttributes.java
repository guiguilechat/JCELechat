package fr.guiguilechat.jcelechat.libs.httpsde.compiled.characterAttributes;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcharacterAttributes
    extends ACachedLinesFetcher<EcharacterAttributes>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/characterAttributes.schema.json";

    public LcharacterAttributes(SDECatalog datasource) {
        super(EcharacterAttributes.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/characterAttributes.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
