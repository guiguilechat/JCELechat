package fr.guiguilechat.jcelechat.libs.httpsde.compiled.races;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Eraces
    extends ACataloged
{
    public int raceID;
    public Eraces.Localized description;
    public int iconID;
    public Eraces.Localized name;
    public int shipTypeID;
    public Object[] skills;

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
