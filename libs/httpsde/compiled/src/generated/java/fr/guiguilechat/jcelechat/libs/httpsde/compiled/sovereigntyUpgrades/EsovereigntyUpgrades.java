package fr.guiguilechat.jcelechat.libs.httpsde.compiled.sovereigntyUpgrades;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EsovereigntyUpgrades
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/sovereigntyUpgrades.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EsovereigntyUpgrades.SovereigntyUpgradesFuel fuel;
    public String mutually_exclusive_group;
    public int power_allocation;
    public int power_production;
    public int workforce_allocation;
    public int workforce_production;

    @Override
    public int hashCode() {
        return (int) typeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EsovereigntyUpgrades) obj).typeID == typeID;
    }

    public class SovereigntyUpgradesFuel {
        public int hourly_upkeep;
        public int startup_cost;
        public int type_id;
    }

    private volatile Etypes type;

    public Etypes type() {
        Etypes ret = this.type;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.type;
                if (ret == null) {
                    ret = catalog().types().byId(typeID);
                    this.type = ret;
                }
            }
        }
        return ret;
    }
}
