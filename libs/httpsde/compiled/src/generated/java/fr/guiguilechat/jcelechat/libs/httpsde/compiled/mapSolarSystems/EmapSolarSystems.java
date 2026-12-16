package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSolarSystems;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapConstellations.EmapConstellations;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapRegions.EmapRegions;

public class EmapSolarSystems
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/mapSolarSystems.schema.json";
    /**
     * PK field
     */
    public int solarSystemID;
    public boolean border;
    public int constellationID;
    public boolean corridor;
    public int[] disallowedAnchorCategories;
    public int[] disallowedAnchorGroups;
    public int factionID;
    public boolean fringe;
    public boolean hub;
    public boolean international;
    public BigDecimal luminosity;
    public EmapSolarSystems.Localized name;
    public int[] planetIDs;
    public EmapSolarSystems.MapSolarSystemsPosition position;
    public EmapSolarSystems.MapSolarSystemsPosition2D position2D;
    public BigDecimal radius;
    public int regionID;
    public boolean regional;
    public String securityClass;
    public BigDecimal securityStatus;
    public int starID;
    public int[] stargateIDs;
    public String visualEffect;
    public int wormholeClassID;

    @Override
    public int hashCode() {
        return (int) solarSystemID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EmapSolarSystems) obj).solarSystemID == solarSystemID;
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

    public class MapSolarSystemsPosition {
        public BigDecimal x;
        public BigDecimal y;
        public BigDecimal z;
    }

    public class MapSolarSystemsPosition2D {
        public BigDecimal x;
        public BigDecimal y;
    }

    private volatile EmapConstellations constellation;

    public EmapConstellations constellation() {
        EmapConstellations ret = this.constellation;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.constellation;
                if (ret == null) {
                    ret = catalog().mapConstellations().byId(constellationID);
                    this.constellation = ret;
                }
            }
        }
        return ret;
    }

    private volatile Efactions faction;

    public Efactions faction() {
        Efactions ret = this.faction;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.faction;
                if (ret == null) {
                    ret = catalog().factions().byId(factionID);
                    this.faction = ret;
                }
            }
        }
        return ret;
    }

    private volatile EmapRegions region;

    public EmapRegions region() {
        EmapRegions ret = this.region;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.region;
                if (ret == null) {
                    ret = catalog().mapRegions().byId(regionID);
                    this.region = ret;
                }
            }
        }
        return ret;
    }
}
