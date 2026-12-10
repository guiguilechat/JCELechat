package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeLists;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EtypeLists
    extends ACataloged
{
    public int typeListID;
    public EtypeLists.Localized displayDescription;
    public EtypeLists.Localized displayName;
    public Object[] excludedCategoryIDs;
    public Object[] excludedGroupIDs;
    public Object[] excludedTypeIDs;
    public Object[] includedCategoryIDs;
    public Object[] includedGroupIDs;
    public Object[] includedTypeIDs;
    public String name;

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
