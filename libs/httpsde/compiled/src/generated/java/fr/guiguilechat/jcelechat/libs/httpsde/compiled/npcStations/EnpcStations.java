package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcStations;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSolarSystems.EmapSolarSystems;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EnpcStations
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/npcStations.schema.json";
    /**
     * PK field
     */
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

    @Override
    public int hashCode() {
        return (int) stationID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EnpcStations) obj).stationID == stationID;
    }

    public class Position {
        public BigDecimal x;
        public BigDecimal y;
        public BigDecimal z;
    }

    private volatile EmapSolarSystems solarSystem;

    public EmapSolarSystems solarSystem() {
        EmapSolarSystems ret = this.solarSystem;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.solarSystem;
                if (ret == null) {
                    ret = catalog().mapSolarSystems().byId(solarSystemID);
                    this.solarSystem = ret;
                }
            }
        }
        return ret;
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
