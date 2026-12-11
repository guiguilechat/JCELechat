package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSolarSystems;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EmapSolarSystems
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/mapSolarSystems.schema.json";
    /**
     * PK field
     */
    public int solarSystemID;
    public boolean border;
    public int constellationID;
    public boolean corridor;
    public Object[] disallowedAnchorCategories;
    public Object[] disallowedAnchorGroups;
    public int factionID;
    public boolean fringe;
    public boolean hub;
    public boolean international;
    public BigDecimal luminosity;
    public EmapSolarSystems.Localized name;
    public Object[] planetIDs;
    public EmapSolarSystems.MapSolarSystemsPosition position;
    public EmapSolarSystems.MapSolarSystemsPosition2D position2D;
    public BigDecimal radius;
    public int regionID;
    public boolean regional;
    public String securityClass;
    public BigDecimal securityStatus;
    public int starID;
    public Object[] stargateIDs;
    public String visualEffect;
    public int wormholeClassID;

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
}
