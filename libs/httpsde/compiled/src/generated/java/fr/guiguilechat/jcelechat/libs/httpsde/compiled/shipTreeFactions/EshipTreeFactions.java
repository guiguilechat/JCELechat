package fr.guiguilechat.jcelechat.libs.httpsde.compiled.shipTreeFactions;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EshipTreeFactions
    extends ACataloged
{
    public int factionID;
    public EshipTreeFactions.Localized description;
    public Object[] elements;
    public String icon;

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
