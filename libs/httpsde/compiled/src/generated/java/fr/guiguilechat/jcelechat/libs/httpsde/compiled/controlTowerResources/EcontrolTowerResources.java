package fr.guiguilechat.jcelechat.libs.httpsde.compiled.controlTowerResources;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;

public class EcontrolTowerResources
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/controlTowerResources.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EcontrolTowerResources.ControlTowerResourcesResources[] resources;

    public class ControlTowerResourcesResources {
        public int factionID;
        public BigDecimal minSecurityLevel;
        public int purpose;
        public int quantity;
        public int resourceTypeID;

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
}
