package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skillPlans;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EskillPlans
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/skillPlans.schema.json";
    /**
     * PK field
     */
    public int skillPlanID;
    public int careerPathID;
    public EskillPlans.Localized description;
    public int factionID;
    public String internalName;
    public EskillPlans.SkillPlansMilestones[] milestones;
    public EskillPlans.Localized name;
    public int npcCorporationDivision;
    public EskillPlans.SkillPlansSkillRequirements[] skillRequirements;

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

    public class SkillPlansMilestones {
        public int level;
        public int typeID;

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

    public class SkillPlansSkillRequirements {
        public int level;
        public int typeID;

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
}
