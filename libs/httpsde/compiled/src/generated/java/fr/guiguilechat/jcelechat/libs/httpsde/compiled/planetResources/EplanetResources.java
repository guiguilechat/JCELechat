package fr.guiguilechat.jcelechat.libs.httpsde.compiled.planetResources;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EplanetResources
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/planetResources.schema.json";
    /**
     * PK field
     */
    public int celestialID;
    public int power;
    public EplanetResources.Reagent reagent;
    public int workforce;

    @Override
    public int hashCode() {
        return (int) celestialID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EplanetResources) obj).celestialID == celestialID;
    }

    public class Reagent {
        public int amount_per_cycle;
        public int cycle_period;
        public int secured_capacity;
        public int type_id;
        public int unsecured_capacity;
    }
}
