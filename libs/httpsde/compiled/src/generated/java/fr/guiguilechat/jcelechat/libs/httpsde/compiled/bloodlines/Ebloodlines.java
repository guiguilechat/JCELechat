package fr.guiguilechat.jcelechat.libs.httpsde.compiled.bloodlines;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.races.Eraces;

public class Ebloodlines
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/bloodlines.schema.json";
    /**
     * PK field
     */
    public int bloodlineID;
    public int charisma;
    public int corporationID;
    public Ebloodlines.Localized description;
    public int iconID;
    public int intelligence;
    public int memory;
    public Ebloodlines.Localized name;
    public int perception;
    public int raceID;
    public int willpower;

    @Override
    public int hashCode() {
        return (int) bloodlineID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((Ebloodlines) obj).bloodlineID == bloodlineID;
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
