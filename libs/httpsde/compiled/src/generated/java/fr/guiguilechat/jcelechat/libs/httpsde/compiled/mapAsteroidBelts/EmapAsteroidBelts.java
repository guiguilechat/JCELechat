package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapAsteroidBelts;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSolarSystems.EmapSolarSystems;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EmapAsteroidBelts
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/mapAsteroidBelts.schema.json";
    /**
     * PK field
     */
    public int asteroidBeltID;
    public int celestialIndex;
    public EmapAsteroidBelts.Localized uniqueName;
    public int orbitID;
    public int orbitIndex;
    public EmapAsteroidBelts.MapAsteroidBeltsPosition position;
    public BigDecimal radius;
    public int solarSystemID;
    public EmapAsteroidBelts.MapAsteroidBeltsStatistics statistics;
    public int typeID;

    @Override
    public int hashCode() {
        return (int) asteroidBeltID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EmapAsteroidBelts) obj).asteroidBeltID == asteroidBeltID;
    }

    public class Localized {
        public String de;
        public String en;
        public String es;
        public String fr;
        public String ja;
        public String ko;
        public String ru;
        public String zh;
    }

    public class MapAsteroidBeltsPosition {
        public BigDecimal x;
        public BigDecimal y;
        public BigDecimal z;
    }

    public class MapAsteroidBeltsStatistics {
        public BigDecimal density;
        public BigDecimal eccentricity;
        public BigDecimal escapeVelocity;
        public boolean locked;
        public BigDecimal massDust;
        public BigDecimal massGas;
        public BigDecimal orbitPeriod;
        public BigDecimal orbitRadius;
        public BigDecimal rotationRate;
        public String spectralClass;
        public BigDecimal surfaceGravity;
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
