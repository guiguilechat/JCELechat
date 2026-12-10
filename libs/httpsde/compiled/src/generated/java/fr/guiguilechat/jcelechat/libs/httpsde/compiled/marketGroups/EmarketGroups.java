package fr.guiguilechat.jcelechat.libs.httpsde.compiled.marketGroups;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EmarketGroups
    extends ACataloged
{
    public int marketGroupID;
    public EmarketGroups.Localized description;
    public boolean hasTypes;
    public int iconID;
    public EmarketGroups.Localized name;
    public int parentGroupID;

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
}
