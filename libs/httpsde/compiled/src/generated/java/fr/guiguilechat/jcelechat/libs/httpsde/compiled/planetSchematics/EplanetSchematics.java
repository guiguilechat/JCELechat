package fr.guiguilechat.jcelechat.libs.httpsde.compiled.planetSchematics;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EplanetSchematics
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/planetSchematics.schema.json";
    /**
     * PK field
     */
    public int schematicID;
    public int cycleTime;
    public EplanetSchematics.Localized name;
    public int[] pins;
    public EplanetSchematics.PlanetSchematicsTypes[] types;

    @Override
    public int hashCode() {
        return (int) schematicID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EplanetSchematics) obj).schematicID == schematicID;
    }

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

    public class PlanetSchematicsTypes {
        public int typeID;
        public boolean isInput;
        public int quantity;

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
