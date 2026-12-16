package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeMaterials;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EtypeMaterials
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/typeMaterials.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EtypeMaterials.TypeMaterialsMaterials[] materials;
    public EtypeMaterials.TypeMaterialsRandomizedMaterials[] randomizedMaterials;

    @Override
    public int hashCode() {
        return (int) typeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EtypeMaterials) obj).typeID == typeID;
    }

    public class TypeMaterialsMaterials {
        public int materialTypeID;
        public int quantity;

        private volatile EtypeMaterials materialType;

        public EtypeMaterials materialType() {
            EtypeMaterials ret = this.materialType;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.materialType;
                    if (ret == null) {
                        ret = catalog().typeMaterials().byId(materialTypeID);
                        this.materialType = ret;
                    }
                }
            }
            return ret;
        }
    }

    public class TypeMaterialsRandomizedMaterials {
        public int materialTypeID;
        public int quantityMax;
        public int quantityMin;

        private volatile EtypeMaterials materialType;

        public EtypeMaterials materialType() {
            EtypeMaterials ret = this.materialType;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.materialType;
                    if (ret == null) {
                        ret = catalog().typeMaterials().byId(materialTypeID);
                        this.materialType = ret;
                    }
                }
            }
            return ret;
        }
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
