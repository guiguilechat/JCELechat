package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaEffects;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EdogmaEffects
    extends ACataloged
{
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
}
