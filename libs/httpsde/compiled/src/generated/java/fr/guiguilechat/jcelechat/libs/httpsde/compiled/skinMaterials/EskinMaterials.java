package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinMaterials;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EskinMaterials
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/skinMaterials.schema.json";
    /**
     * PK field
     */
    public int skinMaterialID;
    public EskinMaterials.Localized displayName;
    public int materialSetID;

    @Override
    public int hashCode() {
        return (int) skinMaterialID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EskinMaterials) obj).skinMaterialID == skinMaterialID;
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
}
