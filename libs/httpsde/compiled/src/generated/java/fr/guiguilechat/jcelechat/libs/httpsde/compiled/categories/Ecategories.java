package fr.guiguilechat.jcelechat.libs.httpsde.compiled.categories;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Ecategories
    extends ACataloged
{
    public int categoryID;
    public int iconID;
    public Ecategories.Localized name;
    public boolean published;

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
