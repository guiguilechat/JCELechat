package fr.guiguilechat.jcelechat.libs.httpsde.compiled.appliedProximityEffects;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.dbuffCollections.EdbuffCollections;

public class EappliedProximityEffects
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/appliedProximityEffects.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EappliedProximityEffects.AppliedProximityEffectsDbuffs[] dbuffs;
    public int delaySeconds;
    public int radius;

    public class AppliedProximityEffectsDbuffs {
        public int dbuffID;
        public BigDecimal value;

        private volatile EdbuffCollections dbuff;

        public EdbuffCollections dbuff() {
            EdbuffCollections ret = this.dbuff;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.dbuff;
                    if (ret == null) {
                        ret = catalog().dbuffCollections().byId(dbuffID);
                        this.dbuff = ret;
                    }
                }
            }
            return ret;
        }
    }
}
