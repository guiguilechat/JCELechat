package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapStars;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EmapStars
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/mapStars.schema.json";
    /**
     * PK field
     */
    public int starID;
    public long radius;
    public int solarSystemID;
    public EmapStars.MapStarsStatistics statistics;
    public int typeID;

    public class MapStarsStatistics {
        public BigDecimal age;
        public BigDecimal life;
        public BigDecimal luminosity;
        public String spectralClass;
        public BigDecimal temperature;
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
