package fr.guiguilechat.jcelechat.libs.httpsde.compiled.fighterAbilities;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EfighterAbilities
    extends ACataloged
{
    public int fighterAbilityID;
    public boolean disallowInHighSec;
    public boolean disallowInLowSec;
    public EfighterAbilities.Localized displayName;
    public int iconID;
    public String targetMode;
    public EfighterAbilities.Localized tooltipText;
    public int turretGraphicID;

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
