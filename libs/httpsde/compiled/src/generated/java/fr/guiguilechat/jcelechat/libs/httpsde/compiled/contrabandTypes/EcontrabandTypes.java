package fr.guiguilechat.jcelechat.libs.httpsde.compiled.contrabandTypes;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EcontrabandTypes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/contrabandTypes.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EcontrabandTypes.ContrabandTypesFactions[] factions;

    @Override
    public int hashCode() {
        return (int) typeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EcontrabandTypes) obj).typeID == typeID;
    }

    public class ContrabandTypesFactions {
        public int factionID;
        public BigDecimal attackMinSec;
        public BigDecimal confiscateMinSec;
        public BigDecimal fineByValue;
        public BigDecimal standingLoss;

        private volatile Efactions faction;

        public Efactions faction() {
            Efactions ret = this.faction;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.faction;
                    if (ret == null) {
                        ret = catalog().factions().byId(factionID);
                        this.faction = ret;
                    }
                }
            }
            return ret;
        }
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
