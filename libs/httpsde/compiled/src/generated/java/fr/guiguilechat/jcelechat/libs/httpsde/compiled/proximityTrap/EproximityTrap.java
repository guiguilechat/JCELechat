package fr.guiguilechat.jcelechat.libs.httpsde.compiled.proximityTrap;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.dbuffCollections.EdbuffCollections;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EproximityTrap
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/proximityTrap.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public int dbuffDuration;
    public EproximityTrap.ProximityTrapDbuffs[] dbuffs;
    public int forceDecloakDuration;
    public int resetDelay;
    public boolean showPerimeterLights;
    public int triggerDelay;
    public int triggerFilterTypeListID;
    public int triggerRange;

    @Override
    public int hashCode() {
        return (int) typeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EproximityTrap) obj).typeID == typeID;
    }

    public class ProximityTrapDbuffs {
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
