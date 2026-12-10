package fr.guiguilechat.jcelechat.libs.httpsde.compiled.archetypes;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Earchetypes
    extends ACataloged
{
    public int archetypeID;
    public Earchetypes.Localized description;
    public Earchetypes.Localized title;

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
