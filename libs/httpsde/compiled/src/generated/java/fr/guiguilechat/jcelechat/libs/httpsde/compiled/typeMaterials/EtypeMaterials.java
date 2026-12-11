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
    }

    public class TypeMaterialsRandomizedMaterials {
        public int materialTypeID;
        public int quantityMax;
        public int quantityMin;
    }
}
