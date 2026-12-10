package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mercenaryTacticalOperations;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EmercenaryTacticalOperations
    extends ACataloged
{
    public int dungeonID;
    public int anarchyImpact;
    public EmercenaryTacticalOperations.Localized description;
    public int developmentImpact;
    public int infomorphBonus;
    public EmercenaryTacticalOperations.Localized name;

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
