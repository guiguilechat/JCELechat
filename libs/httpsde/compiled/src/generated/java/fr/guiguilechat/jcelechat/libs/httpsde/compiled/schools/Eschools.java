package fr.guiguilechat.jcelechat.libs.httpsde.compiled.schools;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.races.Eraces;

public class Eschools
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/schools.schema.json";
    /**
     * PK field
     */
    public int schoolID;
    public int[] careerAgents;
    public int careerID;
    public Eschools.Localized characterDescription;
    public int corporationID;
    public Eschools.Localized description;
    public int iconID;
    public boolean isStarterSpaceSchool;
    public Eschools.Localized name;
    public int raceID;
    public int[] startingStations;
    public Eschools.Localized title;

    @Override
    public int hashCode() {
        return (int) schoolID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((Eschools) obj).schoolID == schoolID;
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
