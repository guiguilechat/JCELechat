package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dynamicItemAttributes;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EdynamicItemAttributes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/dynamicItemAttributes.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EdynamicItemAttributes.DynamicItemAttributesAttributeIDs[] attributeIDs;
    public EdynamicItemAttributes.DynamicItemAttributesInputOutputMapping[] inputOutputMapping;

    public class DynamicItemAttributesAttributeIDs {
        public int attributeID;
        public boolean highIsGood;
        public BigDecimal max;
        public BigDecimal min;
    }

    public class DynamicItemAttributesInputOutputMapping {
        public int[] applicableTypes;
        public int resultingType;
    }
}
