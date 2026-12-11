package fr.guiguilechat.jcelechat.libs.httpsde.compiled.stationOperations;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EstationOperations
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/stationOperations.schema.json";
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
    public Object[] services;
    public Object[] stationTypes;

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
}
