package fr.guiguilechat.jcelechat.libs.httpsde.compiled.epicArcs;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcCharacters.EnpcCharacters;

public class EepicArcs
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/epicArcs.schema.json";
    /**
     * PK field
     */
    public int epicArcID;
    public int arcRestartInterval;
    public int factionID;
    public int iconID;
    public EepicArcs.EpicArcsMissions[] missions;
    public EepicArcs.Localized name;

    @Override
    public int hashCode() {
        return (int) epicArcID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EepicArcs) obj).epicArcID == epicArcID;
    }

    public class EpicArcsMissions {
        public int missionID;
        public int agentID;
        public int failMissionID;
        public int[] nextMissions;

        private volatile EnpcCharacters agent;

        public EnpcCharacters agent() {
            EnpcCharacters ret = this.agent;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.agent;
                    if (ret == null) {
                        ret = catalog().npcCharacters().byId(agentID);
                        this.agent = ret;
                    }
                }
            }
            return ret;
        }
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
