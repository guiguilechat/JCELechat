package fr.guiguilechat.jcelechat.libs.httpsde.compiled.groups;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.categories.Ecategories;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;

public class Egroups
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/groups.schema.json";
    /**
     * PK field
     */
    public int groupID;
    public boolean anchorable;
    public boolean anchored;
    public int categoryID;
    public boolean fittableNonSingleton;
    public int iconID;
    public Egroups.Localized name;
    public boolean published;
    public boolean useBasePrice;

    @Override
    public int hashCode() {
        return (int) groupID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((Egroups) obj).groupID == groupID;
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

    private volatile Ecategories category;

    public Ecategories category() {
        Ecategories ret = this.category;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.category;
                if (ret == null) {
                    ret = catalog().categories().byId(categoryID);
                    this.category = ret;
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
