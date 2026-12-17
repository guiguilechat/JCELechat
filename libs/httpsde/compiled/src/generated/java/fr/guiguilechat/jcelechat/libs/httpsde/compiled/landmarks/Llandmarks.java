package fr.guiguilechat.jcelechat.libs.httpsde.compiled.landmarks;

import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.SDECatalog;

public class Llandmarks
    extends IntegerIndexCache<Elandmarks>
{
    private final SDECatalog datasource;

    public Llandmarks(SDECatalog datasource) {
        super(Elandmarks.class);
        this.datasource = datasource;
    }

    protected int extractId(Elandmarks object) {
        return (object.landmarkID);
    }

    protected String fetchURL() {
        return "https://sde.evetech.net/tranquility/20261217T111834Z/landmarks.jsonl";
    }

    public SDECatalog datasource() {
        return datasource;
    }

    protected void postCreate(Elandmarks o) {
        o.catalog(datasource);
    }
}
