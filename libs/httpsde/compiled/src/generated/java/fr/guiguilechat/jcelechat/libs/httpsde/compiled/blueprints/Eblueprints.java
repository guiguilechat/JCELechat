package fr.guiguilechat.jcelechat.libs.httpsde.compiled.blueprints;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class Eblueprints
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/blueprints.schema.json";
    /**
     * PK field
     */
    public int blueprintTypeID;
    public Eblueprints.BlueprintsActivities activities;
    public int maxProductionLimit;

    @Override
    public int hashCode() {
        return (int) blueprintTypeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((Eblueprints) obj).blueprintTypeID == blueprintTypeID;
    }

    public class Activity {
        public Eblueprints.Material[] materials;
        public Eblueprints.Skill[] skills;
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
        public Eblueprints.Material[] materials;
        public Eblueprints.InventionProduct[] products;
        public Eblueprints.Skill[] skills;
        public int time;
    }

    public class InventionProduct {
        public BigDecimal probability;
        public int quantity;
        public int typeID;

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

    public class Material {
        public int quantity;
        public int typeID;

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

    public class Product {
        public int quantity;
        public int typeID;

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

    public class ProductionActivity {
        public Eblueprints.Material[] materials;
        public Eblueprints.Product[] products;
        public Eblueprints.Skill[] skills;
        public int time;
    }

    public class Skill {
        public int level;
        public int typeID;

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
}
