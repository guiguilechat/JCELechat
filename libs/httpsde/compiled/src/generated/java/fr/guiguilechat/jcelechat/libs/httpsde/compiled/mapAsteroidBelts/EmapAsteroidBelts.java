package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapAsteroidBelts;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EmapAsteroidBelts
    extends ACataloged
{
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
}
