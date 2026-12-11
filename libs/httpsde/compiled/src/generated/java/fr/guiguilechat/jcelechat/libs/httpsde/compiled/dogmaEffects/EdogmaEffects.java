package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaEffects;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;

public class EdogmaEffects
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/dogmaEffects.schema.json";
    /**
     * PK field
     */
    public int effectID;
    public EdogmaEffects.Localized description;
    public boolean disallowAutoRepeat;
    public int dischargeAttributeID;
    public EdogmaEffects.Localized displayName;
    public int distribution;
    public int durationAttributeID;
    public int effectCategoryID;
    public boolean electronicChance;
    public int falloffAttributeID;
    public int fittingUsageChanceAttributeID;
    public String guid;
    public int iconID;
    public boolean isAssistance;
    public boolean isOffensive;
    public boolean isWarpSafe;
    public Object[] modifierInfo;
    public String name;
    public int npcActivationChanceAttributeID;
    public int npcUsageChanceAttributeID;
    public boolean propulsionChance;
    public boolean published;
    public int rangeAttributeID;
    public boolean rangeChance;
    public int resistanceAttributeID;
    public int trackingSpeedAttributeID;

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

    private volatile Eicons icon;

    public Eicons icon() {
        Eicons ret = this.icon;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.icon;
                if (ret == null) {
                    ret = catalog().icons().byId(iconID);
                    this.icon = ret;
                }
            }
        }
        return ret;
    }
}
