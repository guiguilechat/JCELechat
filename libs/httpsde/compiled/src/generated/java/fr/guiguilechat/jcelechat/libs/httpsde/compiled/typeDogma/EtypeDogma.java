package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeDogma;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaAttributes.EdogmaAttributes;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaEffects.EdogmaEffects;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EtypeDogma
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/typeDogma.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EtypeDogma.TypeDogmaDogmaAttributes[] dogmaAttributes;
    public EtypeDogma.TypeDogmaDogmaEffects[] dogmaEffects;

    @Override
    public int hashCode() {
        return (int) typeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EtypeDogma) obj).typeID == typeID;
    }

    public class TypeDogmaDogmaAttributes {
        public int attributeID;
        public BigDecimal value;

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

    public class TypeDogmaDogmaEffects {
        public int effectID;
        public boolean isDefault;

        private volatile EdogmaEffects effect;

        public EdogmaEffects effect() {
            EdogmaEffects ret = this.effect;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.effect;
                    if (ret == null) {
                        ret = catalog().dogmaEffects().byId(effectID);
                        this.effect = ret;
                    }
                }
            }
            return ret;
        }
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
