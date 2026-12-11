package fr.guiguilechat.jcelechat.libs.httpsde.compiled.appliedProximityEffects;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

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
    }
}
