package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dynamicItemAttributes;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaAttributes.EdogmaAttributes;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EdynamicItemAttributes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/dynamicItemAttributes.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EdynamicItemAttributes.DynamicItemAttributesAttributeIDs[] attributeIDs;
    public EdynamicItemAttributes.DynamicItemAttributesInputOutputMapping[] inputOutputMapping;

    @Override
    public int hashCode() {
        return (int) typeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EdynamicItemAttributes) obj).typeID == typeID;
    }

    public class DynamicItemAttributesAttributeIDs {
        public int attributeID;
        public boolean highIsGood;
        public BigDecimal max;
        public BigDecimal min;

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
    }

    public class DynamicItemAttributesInputOutputMapping {
        public int[] applicableTypes;
        public int resultingType;
    }

    private volatile Etypes type;

    public Etypes type() {
        Etypes ret = this.type;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.type;
                if (ret == null) {
                    ret = catalog().types().byId(typeID);
                    this.type = ret;
                }
            }
        }
        return ret;
    }
}
