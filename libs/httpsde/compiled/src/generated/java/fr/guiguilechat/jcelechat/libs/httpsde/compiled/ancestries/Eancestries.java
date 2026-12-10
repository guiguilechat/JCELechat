package fr.guiguilechat.jcelechat.libs.httpsde.compiled.ancestries;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Eancestries
    extends ACataloged
{
    public int ancestryID;
    public int bloodlineID;
    public int charisma;
    public Eancestries.Localized description;
    public int iconID;
    public int intelligence;
    public int memory;
    public Eancestries.Localized name;
    public int perception;
    public String shortDescription;
    public int willpower;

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
