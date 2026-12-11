package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponentPointValues;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EskinrComponentPointValues
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/skinrComponentPointValues.schema.json";
    /**
     * PK field
     */
    public int categoryID;
    public EskinrComponentPointValues.SkinrComponentPointValuesRarities[] rarities;

    public class SkinrComponentPointValuesRarities {
        public int rarityID;
        public int points;
    }
}
