package fr.guiguilechat.jcelechat.libs.httpsde.compiled.metaGroups;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;

public class EmetaGroups
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/metaGroups.schema.json";
    /**
     * PK field
     */
    public int metaGroupID;
    public EmetaGroups.MetaGroupsColor color;
    public EmetaGroups.Localized description;
    public int iconID;
    public String iconSuffix;
    public EmetaGroups.Localized name;

    @Override
    public int hashCode() {
        return (int) metaGroupID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EmetaGroups) obj).metaGroupID == metaGroupID;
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

    public class MetaGroupsColor {
        public BigDecimal r;
        public BigDecimal g;
        public BigDecimal b;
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
