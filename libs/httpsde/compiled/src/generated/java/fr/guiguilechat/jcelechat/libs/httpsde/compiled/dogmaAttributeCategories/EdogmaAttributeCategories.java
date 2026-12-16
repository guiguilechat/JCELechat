package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaAttributeCategories;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.categories.Ecategories;

public class EdogmaAttributeCategories
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/dogmaAttributeCategories.schema.json";
    /**
     * PK field
     */
    public int categoryID;
    public String description;
    public String name;

    @Override
    public int hashCode() {
        return (int) categoryID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EdogmaAttributeCategories) obj).categoryID == categoryID;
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
