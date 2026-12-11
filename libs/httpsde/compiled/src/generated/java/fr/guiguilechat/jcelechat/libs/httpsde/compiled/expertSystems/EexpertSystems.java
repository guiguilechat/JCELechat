package fr.guiguilechat.jcelechat.libs.httpsde.compiled.expertSystems;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EexpertSystems
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/expertSystems.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public int[] associatedShipTypes;
    public int durationDays;
    public boolean hidden;
    public String internalName;
    public boolean retired;
    public EexpertSystems.ExpertSystemsSkillsGranted[] skillsGranted;

    public class ExpertSystemsSkillsGranted {
        public int typeID;
        public int level;
    }
}
