package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaAttributes;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaUnits.EdogmaUnits;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;

public class EdogmaAttributes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/dogmaAttributes.schema.json";
    /**
     * PK field
     */
    public int attributeID;
    public int attributeCategoryID;
    public int chargeRechargeTimeID;
    public int dataType;
    public BigDecimal defaultValue;
    public String description;
    public EdogmaAttributes.Localized displayName;
    public boolean displayWhenZero;
    public boolean highIsGood;
    public int iconID;
    public int maxAttributeID;
    public int minAttributeID;
    public String name;
    public boolean published;
    public boolean stackable;
    public EdogmaAttributes.Localized tooltipDescription;
    public EdogmaAttributes.Localized tooltipTitle;
    public int unitID;

    @Override
    public int hashCode() {
        return (int) attributeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EdogmaAttributes) obj).attributeID == attributeID;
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

    private volatile EdogmaUnits unit;

    public EdogmaUnits unit() {
        EdogmaUnits ret = this.unit;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.unit;
                if (ret == null) {
                    ret = catalog().dogmaUnits().byId(unitID);
                    this.unit = ret;
                }
            }
        }
        return ret;
    }
}
