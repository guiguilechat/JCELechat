package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponentCategories;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.categories.Ecategories;

public class EskinrComponentCategories
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/skinrComponentCategories.schema.json";
    /**
     * PK field
     */
    public int categoryID;
    public String name;

    @Override
    public int hashCode() {
        return (int) categoryID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EskinrComponentCategories) obj).categoryID == categoryID;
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
