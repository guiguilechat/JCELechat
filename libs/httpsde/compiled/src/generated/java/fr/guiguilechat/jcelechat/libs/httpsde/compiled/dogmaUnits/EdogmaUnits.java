package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaUnits;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EdogmaUnits
    extends ACataloged
{
    public int unitID;
    public EdogmaUnits.Localized description;
    public EdogmaUnits.Localized displayName;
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
