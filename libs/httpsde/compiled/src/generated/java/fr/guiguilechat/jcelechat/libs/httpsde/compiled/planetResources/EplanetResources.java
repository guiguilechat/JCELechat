package fr.guiguilechat.jcelechat.libs.httpsde.compiled.planetResources;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EplanetResources
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/planetResources.schema.json";
    /**
     * PK field
     */
    public int celestialID;
    public int power;
    public EplanetResources.Reagent reagent;
    public int workforce;

    public class Reagent {
        public int amount_per_cycle;
        public int cycle_period;
        public int secured_capacity;
        public int type_id;
        public int unsecured_capacity;
    }
}
