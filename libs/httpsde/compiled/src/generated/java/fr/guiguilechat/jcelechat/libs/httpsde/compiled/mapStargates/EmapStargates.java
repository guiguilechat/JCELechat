package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapStargates;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EmapStargates
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/mapStargates.schema.json";
    /**
     * PK field
     */
    public int stargateID;
    public EmapStargates.MapStargatesDestination destination;
    public EmapStargates.MapStargatesPosition position;
    public int solarSystemID;
    public int typeID;

    public class MapStargatesDestination {
        public int solarSystemID;
        public int stargateID;
    }

    public class MapStargatesPosition {
        public BigDecimal x;
        public BigDecimal y;
        public BigDecimal z;
    }

    private volatile Etypes type;

    public Etypes type() {
        Etypes ret = this.type;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.type;
                if (ret == null) {
                    ret = catalog().types().byId(typeID);
                    this.type = ret;
                }
            }
        }
        return ret;
    }
}
