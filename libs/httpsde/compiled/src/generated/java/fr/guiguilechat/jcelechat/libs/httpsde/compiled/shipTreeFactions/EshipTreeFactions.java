package fr.guiguilechat.jcelechat.libs.httpsde.compiled.shipTreeFactions;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;

public class EshipTreeFactions
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/shipTreeFactions.schema.json";
    /**
     * PK field
     */
    public int factionID;
    public EshipTreeFactions.Localized description;
    public EshipTreeFactions.ShipTreeFactionsElements[] elements;
    public String icon;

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

    public class ShipTreeFactionsElements {
        public int position;
        public int elementID;
    }

    private volatile Efactions faction;

    public Efactions faction() {
        Efactions ret = this.faction;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.faction;
                if (ret == null) {
                    ret = catalog().factions().byId(factionID);
                    this.faction = ret;
                }
            }
        }
        return ret;
    }
}
