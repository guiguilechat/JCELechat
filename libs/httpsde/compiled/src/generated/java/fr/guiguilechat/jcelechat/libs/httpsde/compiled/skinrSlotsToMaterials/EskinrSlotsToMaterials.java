package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlotsToMaterials;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;

public class EskinrSlotsToMaterials
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/skinrSlotsToMaterials.schema.json";
    /**
     * PK field
     */
    public int factionID;
    public EskinrSlotsToMaterials.SkinrSlotsToMaterialsSlots[] slots;

    public class SkinrSlotsToMaterialsSlots {
        public int materialID;
        public int slotID;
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
