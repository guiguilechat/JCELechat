package fr.guiguilechat.jcelechat.libs.httpsde.compiled.groups;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Egroups
    extends ACataloged
{
    public int groupID;
    public boolean anchorable;
    public boolean anchored;
    public int categoryID;
    public boolean fittableNonSingleton;
    public int iconID;
    public Egroups.Localized name;
    public boolean published;
    public boolean useBasePrice;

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
