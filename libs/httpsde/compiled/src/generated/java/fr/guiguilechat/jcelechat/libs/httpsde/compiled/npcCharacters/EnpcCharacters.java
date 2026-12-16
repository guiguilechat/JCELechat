package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcCharacters;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ancestries.Eancestries;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.bloodlines.Ebloodlines;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.races.Eraces;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EnpcCharacters
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/npcCharacters.schema.json";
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
    public EnpcCharacters.NpcCharactersSkills[] skills;
    public String startDate;
    public boolean uniqueName;

    @Override
    public int hashCode() {
        return (int) characterID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EnpcCharacters) obj).characterID == characterID;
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

    public class NpcCharactersAgent {
        public int agentTypeID;
        public int divisionID;
        public boolean isLocator;
        public int level;
    }

    public class NpcCharactersSkills {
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

    private volatile Eancestries ancestry;

    public Eancestries ancestry() {
        Eancestries ret = this.ancestry;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.ancestry;
                if (ret == null) {
                    ret = catalog().ancestries().byId(ancestryID);
                    this.ancestry = ret;
                }
            }
        }
        return ret;
    }

    private volatile Ebloodlines bloodline;

    public Ebloodlines bloodline() {
        Ebloodlines ret = this.bloodline;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.bloodline;
                if (ret == null) {
                    ret = catalog().bloodlines().byId(bloodlineID);
                    this.bloodline = ret;
                }
            }
        }
        return ret;
    }

    private volatile Eraces race;

    public Eraces race() {
        Eraces ret = this.race;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.race;
                if (ret == null) {
                    ret = catalog().races().byId(raceID);
                    this.race = ret;
                }
            }
        }
        return ret;
    }
}
