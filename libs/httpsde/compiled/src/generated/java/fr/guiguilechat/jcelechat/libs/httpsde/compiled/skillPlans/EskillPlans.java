package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skillPlans;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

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
    public Object[] milestones;
    public EskillPlans.Localized name;
    public int npcCorporationDivision;
    public Object[] skillRequirements;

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
