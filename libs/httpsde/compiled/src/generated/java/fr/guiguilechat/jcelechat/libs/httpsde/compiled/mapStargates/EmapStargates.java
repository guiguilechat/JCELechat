package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapStargates;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSolarSystems.EmapSolarSystems;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EmapStargates
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/mapStargates.schema.json";
    /**
     * PK field
     */
    public int stargateID;
    public EmapStargates.MapStargatesDestination destination;
    public EmapStargates.MapStargatesPosition position;
    public int solarSystemID;
    public int typeID;

    @Override
    public int hashCode() {
        return (int) stargateID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EmapStargates) obj).stargateID == stargateID;
    }

    public class MapStargatesDestination {
        public int solarSystemID;
        public int stargateID;

        private volatile EmapSolarSystems solarSystem;

        public EmapSolarSystems solarSystem() {
            EmapSolarSystems ret = this.solarSystem;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.solarSystem;
                    if (ret == null) {
                        ret = catalog().mapSolarSystems().byId(solarSystemID);
                        this.solarSystem = ret;
                    }
                }
            }
            return ret;
        }
    }

    public class MapStargatesPosition {
        public BigDecimal x;
        public BigDecimal y;
        public BigDecimal z;
    }

    private volatile EmapSolarSystems solarSystem;

    public EmapSolarSystems solarSystem() {
        EmapSolarSystems ret = this.solarSystem;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.solarSystem;
                if (ret == null) {
                    ret = catalog().mapSolarSystems().byId(solarSystemID);
                    this.solarSystem = ret;
                }
            }
        }
        return ret;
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
