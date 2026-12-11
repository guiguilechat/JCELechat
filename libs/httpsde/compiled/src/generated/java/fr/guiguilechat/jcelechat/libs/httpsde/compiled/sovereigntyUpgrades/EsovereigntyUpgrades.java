package fr.guiguilechat.jcelechat.libs.httpsde.compiled.sovereigntyUpgrades;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EsovereigntyUpgrades
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/sovereigntyUpgrades.schema.json";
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

    public class SovereigntyUpgradesFuel {
        public int hourly_upkeep;
        public int startup_cost;
        public int type_id;
    }
}
