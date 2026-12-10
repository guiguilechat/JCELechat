package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinLicenses;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class LskinLicenses
    extends ACachedLinesFetcher<EskinLicenses>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/skinLicenses.schema.json";

    public LskinLicenses(SDECatalog datasource) {
        super(EskinLicenses.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/skinLicenses.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
