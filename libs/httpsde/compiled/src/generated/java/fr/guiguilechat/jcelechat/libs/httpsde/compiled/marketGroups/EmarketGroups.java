package fr.guiguilechat.jcelechat.libs.httpsde.compiled.marketGroups;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;

public class EmarketGroups
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/marketGroups.schema.json";
    /**
     * PK field
     */
    public int marketGroupID;
    public EmarketGroups.Localized description;
    public boolean hasTypes;
    public int iconID;
    public EmarketGroups.Localized name;
    public int parentGroupID;

    @Override
    public int hashCode() {
        return (int) marketGroupID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EmarketGroups) obj).marketGroupID == marketGroupID;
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
}
