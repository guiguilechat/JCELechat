package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapConstellations;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapRegions.EmapRegions;

public class EmapConstellations
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/mapConstellations.schema.json";
    /**
     * PK field
     */
    public int constellationID;
    public int factionID;
    public EmapConstellations.Localized name;
    public EmapConstellations.MapConstellationsPosition position;
    public int regionID;
    public int[] solarSystemIDs;
    public int wormholeClassID;

    @Override
    public int hashCode() {
        return (int) constellationID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EmapConstellations) obj).constellationID == constellationID;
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

    public class MapConstellationsPosition {
        public BigDecimal x;
        public BigDecimal y;
        public BigDecimal z;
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
