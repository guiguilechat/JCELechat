package fr.guiguilechat.jcelechat.libs.httpsde.compiled.characterAttributes;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaAttributes.EdogmaAttributes;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;

public class EcharacterAttributes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/characterAttributes.schema.json";
    /**
     * PK field
     */
    public int attributeID;
    public String description;
    public int iconID;
    public EcharacterAttributes.Localized name;
    public String notes;
    public String shortDescription;

    @Override
    public int hashCode() {
        return (int) attributeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EcharacterAttributes) obj).attributeID == attributeID;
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

    private volatile EdogmaAttributes attribute;

    public EdogmaAttributes attribute() {
        EdogmaAttributes ret = this.attribute;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.attribute;
                if (ret == null) {
                    ret = catalog().dogmaAttributes().byId(attributeID);
                    this.attribute = ret;
                }
            }
        }
        return ret;
    }

    private volatile Eicons icon;

    public Eicons icon() {
        Eicons ret = this.icon;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.icon;
                if (ret == null) {
                    ret = catalog().icons().byId(iconID);
                    this.icon = ret;
                }
            }
        }
        return ret;
    }
}
