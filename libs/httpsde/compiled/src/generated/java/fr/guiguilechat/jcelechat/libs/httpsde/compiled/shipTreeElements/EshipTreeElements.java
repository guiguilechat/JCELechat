package fr.guiguilechat.jcelechat.libs.httpsde.compiled.shipTreeElements;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EshipTreeElements
    extends ACataloged
{
    public int elementID;
    public EshipTreeElements.Localized description;
    public String icon;
    public EshipTreeElements.Localized name;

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
