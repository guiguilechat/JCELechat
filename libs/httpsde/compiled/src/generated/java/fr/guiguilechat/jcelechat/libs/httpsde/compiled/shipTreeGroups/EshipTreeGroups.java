package fr.guiguilechat.jcelechat.libs.httpsde.compiled.shipTreeGroups;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.groups.Egroups;

public class EshipTreeGroups
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/shipTreeGroups.schema.json";
    /**
     * PK field
     */
    public int groupID;
    public EshipTreeGroups.Localized description;
    public EshipTreeGroups.ShipTreeGroupsElements[] elements;
    public String icon;
    public String iconLarge;
    public String iconSmall;
    public String iconSmallNPC;
    public EshipTreeGroups.Localized name;
    public EshipTreeGroups.ShipTreeGroupsPreReqSkills[] preReqSkills;

    @Override
    public int hashCode() {
        return (int) groupID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EshipTreeGroups) obj).groupID == groupID;
    }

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

    public class ShipTreeGroupsElements {
        public int position;
        public int elementID;
    }

    public class ShipTreeGroupsPreReqSkills {
        public int factionID;
        public EshipTreeGroups.ShipTreeGroupsPreReqSkillsSkills[] skills;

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

    public class ShipTreeGroupsPreReqSkillsSkills {
        public int skillTypeID;
        public boolean display;
        public int level;
    }

    private volatile Egroups group;

    public Egroups group() {
        Egroups ret = this.group;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.group;
                if (ret == null) {
                    ret = catalog().groups().byId(groupID);
                    this.group = ret;
                }
            }
        }
        return ret;
    }
}
