package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcStations;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EnpcStations
    extends ACataloged
{
    public int stationID;
    public int celestialIndex;
    public int operationID;
    public int orbitID;
    public int orbitIndex;
    public int ownerID;
    public EnpcStations.Position position;
    public BigDecimal reprocessingEfficiency;
    public int reprocessingHangarFlag;
    public BigDecimal reprocessingStationsTake;
    public int solarSystemID;
    public int typeID;
    public boolean useOperationName;

    public class Position {
        public BigDecimal x;
        public BigDecimal y;
        public BigDecimal z;
    }
}
