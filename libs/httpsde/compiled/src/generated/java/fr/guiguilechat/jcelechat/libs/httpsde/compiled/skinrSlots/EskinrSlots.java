package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlots;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EskinrSlots
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/skinrSlots.schema.json";
    /**
     * PK field
     */
    public int slotID;
    public int[] allowedDesignComponentCategories;
    public int category;
    public EskinrSlots.Localized name;

    @Override
    public int hashCode() {
        return (int) slotID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EskinrSlots) obj).slotID == slotID;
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
