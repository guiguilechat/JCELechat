package fr.guiguilechat.jcelechat.libs.httpsde.compiled.stationStandingsRestrictions;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EstationStandingsRestrictions
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/stationStandingsRestrictions.schema.json";
    /**
     * PK field
     */
    public int id;
    public EstationStandingsRestrictions.StationStandingsRestrictionsServices[] services;

    public class StationStandingsRestrictionsServices {
        public int serviceID;
        public BigDecimal standing;
    }
}
