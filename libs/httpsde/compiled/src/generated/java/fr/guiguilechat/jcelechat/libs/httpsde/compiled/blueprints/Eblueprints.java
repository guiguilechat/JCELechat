package fr.guiguilechat.jcelechat.libs.httpsde.compiled.blueprints;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Eblueprints
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/blueprints.schema.json";
    /**
     * PK field
     */
    public int blueprintTypeID;
    public Eblueprints.BlueprintsActivities activities;
    public int maxProductionLimit;

    public class Activity {
        public Object[] materials;
        public Object[] skills;
        public int time;
    }

    public class BlueprintsActivities {
        public Eblueprints.Activity copying;
        public Eblueprints.InventionActivity invention;
        public Eblueprints.ProductionActivity manufacturing;
        public Eblueprints.ProductionActivity reaction;
        public Eblueprints.Activity research_material;
        public Eblueprints.Activity research_time;
    }

    public class InventionActivity {
        public Object[] materials;
        public Object[] products;
        public Object[] skills;
        public int time;
    }

    public class ProductionActivity {
        public Object[] materials;
        public Object[] products;
        public Object[] skills;
        public int time;
    }
}
