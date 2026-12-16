package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapPlanets;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.IntStream;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSolarSystems.EmapSolarSystems;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcStations.EnpcStations;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EmapPlanets
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/mapPlanets.schema.json";
    /**
     * PK field
     */
    public int planetID;
    public int[] asteroidBeltIDs;
    public EmapPlanets.MapPlanetsAttributes attributes;
    public int celestialIndex;
    public int[] moonIDs;
    public EmapPlanets.Localized uniqueName;
    public int[] npcStationIDs;
    public int orbitID;
    public EmapPlanets.MapPlanetsPosition position;
    public long radius;
    public int solarSystemID;
    public EmapPlanets.MapPlanetsStatistics statistics;
    public int typeID;

    @Override
    public int hashCode() {
        return (int) planetID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EmapPlanets) obj).planetID == planetID;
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

    public class MapPlanetsAttributes {
        public int heightMap1;
        public int heightMap2;
        public boolean population;
        public int shaderPreset;
    }

    public class MapPlanetsPosition {
        public BigDecimal x;
        public BigDecimal y;
        public BigDecimal z;
    }

    public class MapPlanetsStatistics {
        public BigDecimal density;
        public BigDecimal eccentricity;
        public BigDecimal escapeVelocity;
        public boolean locked;
        public BigDecimal massDust;
        public BigDecimal massGas;
        public BigDecimal orbitPeriod;
        public BigDecimal orbitRadius;
        public BigDecimal pressure;
        public BigDecimal rotationRate;
        public String spectralClass;
        public BigDecimal surfaceGravity;
        public BigDecimal temperature;
    }

    private volatile List<EnpcStations> npcStations;

    public List<EnpcStations> npcStations() {
        List<EnpcStations> ret = this.npcStations;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.npcStations;
                if (ret == null) {
                    ret = IntStream.of(npcStationIDs).mapToObj(catalog().npcStations()::byId).toList();
                    this.npcStations = ret;
                }
            }
        }
        return ret;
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
