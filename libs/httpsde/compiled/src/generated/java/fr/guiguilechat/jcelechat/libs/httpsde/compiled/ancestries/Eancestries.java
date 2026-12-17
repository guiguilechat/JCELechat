package fr.guiguilechat.jcelechat.libs.httpsde.compiled.ancestries;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.bloodlines.Ebloodlines;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;

public class Eancestries
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/ancestries.schema.json";
    /**
     * PK field
     */
    public int ancestryID;
    public int bloodlineID;
    public int charisma;
    public Eancestries.Localized description;
    public int iconID;
    public int intelligence;
    public int memory;
    public Eancestries.Localized name;
    public int perception;
    public String shortDescription;
    public int willpower;

    @Override
    public int hashCode() {
        return (int) ancestryID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((Eancestries) obj).ancestryID == ancestryID;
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
