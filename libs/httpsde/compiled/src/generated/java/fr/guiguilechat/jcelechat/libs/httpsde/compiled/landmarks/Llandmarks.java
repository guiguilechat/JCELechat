package fr.guiguilechat.jcelechat.libs.httpsde.compiled.landmarks;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Llandmarks
    extends ACachedLinesFetcher<Elandmarks>
{
    private final SDECatalog datasource;
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261210T110753Z/landmarks.schema.json";

    public Llandmarks(SDECatalog datasource) {
        super(Elandmarks.class);
        this.datasource = datasource;
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261210T110753Z/landmarks.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }
}
