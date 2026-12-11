package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlots;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EskinrSlots
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/skinrSlots.schema.json";
    /**
     * PK field
     */
    public int slotID;
    public Object[] allowedDesignComponentCategories;
    public int category;
    public EskinrSlots.Localized name;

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
