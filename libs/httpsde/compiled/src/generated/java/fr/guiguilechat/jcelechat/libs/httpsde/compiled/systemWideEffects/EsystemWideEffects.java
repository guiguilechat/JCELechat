package fr.guiguilechat.jcelechat.libs.httpsde.compiled.systemWideEffects;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.dbuffCollections.EdbuffCollections;

public class EsystemWideEffects
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/systemWideEffects.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EsystemWideEffects.SystemWideEffectsDbuffs[] dbuffs;
    public int eligibleTypeListID;
    public int environmentTypeID;

    public class SystemWideEffectsDbuffs {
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
