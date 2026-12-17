package fr.guiguilechat.jcelechat.libs.httpsde.compiled.appliedProximityEffects;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.dbuffCollections.EdbuffCollections;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EappliedProximityEffects
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/appliedProximityEffects.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EappliedProximityEffects.AppliedProximityEffectsDbuffs[] dbuffs;
    public int delaySeconds;
    public int radius;

    @Override
    public int hashCode() {
        return (int) typeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EappliedProximityEffects) obj).typeID == typeID;
    }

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
