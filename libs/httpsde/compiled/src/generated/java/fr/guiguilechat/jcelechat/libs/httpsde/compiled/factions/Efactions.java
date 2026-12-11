package fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;

public class Efactions
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/factions.schema.json";
    /**
     * PK field
     */
    public int factionID;
    public int corporationID;
    public Efactions.Localized description;
    public String flatLogo;
    public String flatLogoWithName;
    public int iconID;
    public Object[] memberRaces;
    public int militiaCorporationID;
    public Efactions.Localized name;
    public Efactions.Localized shortDescription;
    public BigDecimal sizeFactor;
    public int solarSystemID;
    public boolean uniqueName;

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
