package fr.guiguilechat.jcelechat.libs.httpsde.compiled.stationStandingsRestrictions;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EstationStandingsRestrictions
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/stationStandingsRestrictions.schema.json";
    /**
     * PK field
     */
    public int id;
    public EstationStandingsRestrictions.StationStandingsRestrictionsServices[] services;

    @Override
    public int hashCode() {
        return (int) id;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EstationStandingsRestrictions) obj).id == id;
    }

    public class StationStandingsRestrictionsServices {
        public int serviceID;
        public BigDecimal standing;
    }
}
