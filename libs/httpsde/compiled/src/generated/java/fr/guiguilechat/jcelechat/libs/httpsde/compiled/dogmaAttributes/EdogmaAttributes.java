package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaAttributes;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EdogmaAttributes
    extends ACataloged
{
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
