package fr.guiguilechat.jcelechat.libs.httpsde.compiled.fighterAbilities;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;

public class EfighterAbilities
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/fighterAbilities.schema.json";
    /**
     * PK field
     */
    public int fighterAbilityID;
    public boolean disallowInHighSec;
    public boolean disallowInLowSec;
    public EfighterAbilities.Localized displayName;
    public int iconID;
    public String targetMode;
    public EfighterAbilities.Localized tooltipText;
    public int turretGraphicID;

    @Override
    public int hashCode() {
        return (int) fighterAbilityID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EfighterAbilities) obj).fighterAbilityID == fighterAbilityID;
    }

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

    private volatile Eicons icon;

    public Eicons icon() {
        Eicons ret = this.icon;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.icon;
                if (ret == null) {
                    ret = catalog().icons().byId(iconID);
                    this.icon = ret;
                }
            }
        }
        return ret;
    }
}
