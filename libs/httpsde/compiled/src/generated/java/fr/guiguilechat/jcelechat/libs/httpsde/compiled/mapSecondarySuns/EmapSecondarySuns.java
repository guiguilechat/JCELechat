package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSecondarySuns;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EmapSecondarySuns
    extends ACataloged
{
    public int sunID;
    public int effectBeaconTypeID;
    public EmapSecondarySuns.MapSecondarySunsPosition position;
    public int solarSystemID;
    public int typeID;

    public class MapSecondarySunsPosition {
        public BigDecimal x;
        public BigDecimal y;
        public BigDecimal z;
    }
}
