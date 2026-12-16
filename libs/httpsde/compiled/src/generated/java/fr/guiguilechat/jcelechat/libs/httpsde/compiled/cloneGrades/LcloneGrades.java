package fr.guiguilechat.jcelechat.libs.httpsde.compiled.cloneGrades;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LcloneGrades
    extends IntegerIndexCache<EcloneGrades>
{
    private final SDECatalog datasource;

    public LcloneGrades(SDECatalog datasource) {
        super(EcloneGrades.class);
        this.datasource = datasource;
    }

    protected int extractId(EcloneGrades object) {
        return (object.cloneGradeID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261216T110833Z/cloneGrades.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EcloneGrades o) {
        o.catalog(datasource);
    }
}
