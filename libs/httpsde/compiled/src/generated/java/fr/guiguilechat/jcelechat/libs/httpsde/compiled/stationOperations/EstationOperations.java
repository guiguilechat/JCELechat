package fr.guiguilechat.jcelechat.libs.httpsde.compiled.stationOperations;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.races.Eraces;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EstationOperations
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/stationOperations.schema.json";
    /**
     * PK field
     */
    public int operationID;
    public int activityID;
    public BigDecimal border;
    public BigDecimal corridor;
    public EstationOperations.Localized description;
    public BigDecimal fringe;
    public BigDecimal hub;
    public BigDecimal manufacturingFactor;
    public EstationOperations.Localized operationName;
    public BigDecimal ratio;
    public BigDecimal researchFactor;
    public int[] services;
    public EstationOperations.StationOperationsStationTypes[] stationTypes;

    @Override
    public int hashCode() {
        return (int) operationID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EstationOperations) obj).operationID == operationID;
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

    public class StationOperationsStationTypes {
        public int raceID;
        public int typeID;

        private volatile Eraces race;

        public Eraces race() {
            Eraces ret = this.race;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.race;
                    if (ret == null) {
                        ret = catalog().races().byId(raceID);
                        this.race = ret;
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
}
