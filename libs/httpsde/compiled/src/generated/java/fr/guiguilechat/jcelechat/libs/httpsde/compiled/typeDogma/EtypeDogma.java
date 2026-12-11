package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeDogma;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EtypeDogma
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/typeDogma.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EtypeDogma.TypeDogmaDogmaAttributes[] dogmaAttributes;
    public EtypeDogma.TypeDogmaDogmaEffects[] dogmaEffects;

    public class TypeDogmaDogmaAttributes {
        public int attributeID;
        public BigDecimal value;
    }

    public class TypeDogmaDogmaEffects {
        public int effectID;
        public boolean isDefault;
    }
}
