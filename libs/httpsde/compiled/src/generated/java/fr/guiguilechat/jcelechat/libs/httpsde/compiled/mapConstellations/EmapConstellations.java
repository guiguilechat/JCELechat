package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapConstellations;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EmapConstellations
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/mapConstellations.schema.json";
    /**
     * PK field
     */
    public int constellationID;
    public int factionID;
    public EmapConstellations.Localized name;
    public EmapConstellations.MapConstellationsPosition position;
    public int regionID;
    public Object[] solarSystemIDs;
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

    public class MapConstellationsPosition {
        public BigDecimal x;
        public BigDecimal y;
        public BigDecimal z;
    }
}
