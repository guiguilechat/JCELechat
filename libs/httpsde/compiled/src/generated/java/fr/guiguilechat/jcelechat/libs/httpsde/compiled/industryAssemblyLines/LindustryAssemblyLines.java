package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryAssemblyLines;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LindustryAssemblyLines
    extends IntegerIndexCache<EindustryAssemblyLines>
{
    private final SDECatalog datasource;

    public LindustryAssemblyLines(SDECatalog datasource) {
        super(EindustryAssemblyLines.class);
        this.datasource = datasource;
    }

    protected int extractId(EindustryAssemblyLines object) {
        return (object.assemblyLineID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/industryAssemblyLines.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(EindustryAssemblyLines o) {
        o.catalog(datasource);
    }
}
