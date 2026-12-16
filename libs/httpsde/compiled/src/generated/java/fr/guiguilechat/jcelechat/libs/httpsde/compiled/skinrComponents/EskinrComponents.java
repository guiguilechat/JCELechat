package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponents;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EskinrComponents
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/skinrComponents.schema.json";
    /**
     * PK field
     */
    public int componentID;
    public EskinrComponents.SkinrComponentsAssociatedTypeIDs[] associatedTypeIds;
    public int category;
    public String finish;
    public String iconFile;
    public EskinrComponents.Localized name;
    public String projectionTypeU;
    public String projectionTypeV;
    public boolean published;
    public int rarity;
    public String resourceFile;
    public EskinrComponents.SkinrComponentsSequenceBinder sequenceBinder;

    @Override
    public int hashCode() {
        return (int) componentID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EskinrComponents) obj).componentID == componentID;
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

    public class SkinrComponentsAssociatedTypeIDs {
        public int licenseUsesGranted;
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

    public class SkinrComponentsSequenceBinder {
        public int count;
        public int itemTypeID;
    }
}
