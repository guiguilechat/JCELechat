package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapStars;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSolarSystems.EmapSolarSystems;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EmapStars
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/mapStars.schema.json";
    /**
     * PK field
     */
    public int starID;
    public long radius;
    public int solarSystemID;
    public EmapStars.MapStarsStatistics statistics;
    public int typeID;

    @Override
    public int hashCode() {
        return (int) starID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EmapStars) obj).starID == starID;
    }

    public class MapStarsStatistics {
        public BigDecimal age;
        public BigDecimal life;
        public BigDecimal luminosity;
        public String spectralClass;
        public BigDecimal temperature;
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
