package fr.guiguilechat.jcelechat.libs.httpsde.compiled.cloneGrades;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcloneGrades
    extends ACachedLinesFetcher<EcloneGrades>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/cloneGrades.schema.json";

    public LcloneGrades(SDECatalog datasource) {
        super(EcloneGrades.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/cloneGrades.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
