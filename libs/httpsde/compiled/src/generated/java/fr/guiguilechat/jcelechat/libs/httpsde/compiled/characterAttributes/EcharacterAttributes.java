package fr.guiguilechat.jcelechat.libs.httpsde.compiled.characterAttributes;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EcharacterAttributes
    extends ACataloged
{
    public int attributeID;
    public String description;
    public int iconID;
    public EcharacterAttributes.Localized name;
    public String notes;
    public String shortDescription;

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
