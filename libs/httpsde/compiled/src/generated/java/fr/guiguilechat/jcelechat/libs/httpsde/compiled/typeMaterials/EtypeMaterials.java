package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeMaterials;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EtypeMaterials
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/typeMaterials.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EtypeMaterials.TypeMaterialsMaterials[] materials;
    public EtypeMaterials.TypeMaterialsRandomizedMaterials[] randomizedMaterials;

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
}
