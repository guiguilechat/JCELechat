package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapRegions;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EmapRegions
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/mapRegions.schema.json";
    /**
     * PK field
     */
    public int regionID;
    public Object[] constellationIDs;
    public EmapRegions.Localized description;
    public int factionID;
    public EmapRegions.Localized name;
    public int nebulaID;
    public EmapRegions.MapRegionsPosition position;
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

    public class MapRegionsPosition {
        public BigDecimal x;
        public BigDecimal y;
        public BigDecimal z;
    }
}
