package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponentPointValues;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.categories.Ecategories;

public class EskinrComponentPointValues
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/skinrComponentPointValues.schema.json";
    /**
     * PK field
     */
    public int categoryID;
    public EskinrComponentPointValues.SkinrComponentPointValuesRarities[] rarities;

    @Override
    public int hashCode() {
        return (int) categoryID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EskinrComponentPointValues) obj).categoryID == categoryID;
    }

    public class SkinrComponentPointValuesRarities {
        public int rarityID;
        public int points;
    }

    private volatile Ecategories category;

    public Ecategories category() {
        Ecategories ret = this.category;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.category;
                if (ret == null) {
                    ret = catalog().categories().byId(categoryID);
                    this.category = ret;
                }
            }
        }
        return ret;
    }
}
