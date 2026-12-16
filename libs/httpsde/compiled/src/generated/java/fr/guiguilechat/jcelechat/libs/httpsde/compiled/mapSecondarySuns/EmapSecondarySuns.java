package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSecondarySuns;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSolarSystems.EmapSolarSystems;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EmapSecondarySuns
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/mapSecondarySuns.schema.json";
    /**
     * PK field
     */
    public int sunID;
    public int effectBeaconTypeID;
    public EmapSecondarySuns.MapSecondarySunsPosition position;
    public int solarSystemID;
    public int typeID;

    @Override
    public int hashCode() {
        return (int) sunID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EmapSecondarySuns) obj).sunID == sunID;
    }

    public class MapSecondarySunsPosition {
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
