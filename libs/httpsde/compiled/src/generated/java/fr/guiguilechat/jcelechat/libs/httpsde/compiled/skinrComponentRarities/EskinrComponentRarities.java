package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponentRarities;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EskinrComponentRarities
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/skinrComponentRarities.schema.json";
    /**
     * PK field
     */
    public int rarityID;
    public EskinrComponentRarities.Localized name;
    public int rank;

    @Override
    public int hashCode() {
        return (int) rarityID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EskinrComponentRarities) obj).rarityID == rarityID;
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
