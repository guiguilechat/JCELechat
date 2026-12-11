package fr.guiguilechat.jcelechat.libs.httpsde.compiled.contrabandTypes;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EcontrabandTypes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/contrabandTypes.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EcontrabandTypes.ContrabandTypesFactions[] factions;

    public class ContrabandTypesFactions {
        public int factionID;
        public BigDecimal attackMinSec;
        public BigDecimal confiscateMinSec;
        public BigDecimal fineByValue;
        public BigDecimal standingLoss;
    }
}
