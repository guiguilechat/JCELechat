package fr.guiguilechat.jcelechat.libs.httpsde.compiled.metaGroups;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EmetaGroups
    extends ACataloged
{
    public int metaGroupID;
    public EmetaGroups.MetaGroupsColor color;
    public EmetaGroups.Localized description;
    public int iconID;
    public String iconSuffix;
    public EmetaGroups.Localized name;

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
}
