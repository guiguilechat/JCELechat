package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapRegions;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;

public class EmapRegions
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/mapRegions.schema.json";
    /**
     * PK field
     */
    public int regionID;
    public int[] constellationIDs;
    public EmapRegions.Localized description;
    public int factionID;
    public EmapRegions.Localized name;
    public int nebulaID;
    public EmapRegions.MapRegionsPosition position;
    public int wormholeClassID;

    @Override
    public int hashCode() {
        return (int) regionID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EmapRegions) obj).regionID == regionID;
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

    public class MapRegionsPosition {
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
}
