package fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Efactions
    extends ACataloged
{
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
}
