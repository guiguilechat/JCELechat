package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcCharacters;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EnpcCharacters
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/npcCharacters.schema.json";
    /**
     * PK field
     */
    public int characterID;
    public EnpcCharacters.NpcCharactersAgent agent;
    public int ancestryID;
    public int bloodlineID;
    public int careerID;
    public boolean ceo;
    public int corporationID;
    public String description;
    public int locationID;
    public int raceID;
    public int schoolID;
    public int specialityID;
    public boolean gender;
    public EnpcCharacters.Localized name;
    public Object[] skills;
    public String startDate;
    public boolean uniqueName;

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

    public class NpcCharactersAgent {
        public int agentTypeID;
        public int divisionID;
        public boolean isLocator;
        public int level;
    }
}
