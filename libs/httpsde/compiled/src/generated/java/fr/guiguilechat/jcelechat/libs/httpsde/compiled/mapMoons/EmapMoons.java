package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapMoons;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.IntStream;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSolarSystems.EmapSolarSystems;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcStations.EnpcStations;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EmapMoons
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/mapMoons.schema.json";
    /**
     * PK field
     */
    public int moonID;
    public EmapMoons.MapMoonsAttributes attributes;
    public int celestialIndex;
    public EmapMoons.Localized uniqueName;
    public int[] npcStationIDs;
    public int orbitID;
    public int orbitIndex;
    public EmapMoons.MapMoonsPosition position;
    public BigDecimal radius;
    public int solarSystemID;
    public EmapMoons.MapMoonsStatistics statistics;
    public int typeID;

    @Override
    public int hashCode() {
        return (int) moonID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EmapMoons) obj).moonID == moonID;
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

    public class MapMoonsAttributes {
        public int heightMap1;
        public int heightMap2;
        public int shaderPreset;
    }

    public class MapMoonsPosition {
        public BigDecimal x;
        public BigDecimal y;
        public BigDecimal z;
    }

    public class MapMoonsStatistics {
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
