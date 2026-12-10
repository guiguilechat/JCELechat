package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapStars;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EmapStars
    extends ACataloged
{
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
}
