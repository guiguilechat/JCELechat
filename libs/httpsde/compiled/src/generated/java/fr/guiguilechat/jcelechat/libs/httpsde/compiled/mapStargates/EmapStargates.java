package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapStargates;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EmapStargates
    extends ACataloged
{
    public int stargateID;
    public EmapStargates.MapStargatesDestination destination;
    public EmapStargates.MapStargatesPosition position;
    public int solarSystemID;
    public int typeID;

    public class MapStargatesDestination {
        public int solarSystemID;
        public int stargateID;
    }

    public class MapStargatesPosition {
        public BigDecimal x;
        public BigDecimal y;
        public BigDecimal z;
    }
}
