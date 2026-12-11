package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeElements;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EtypeElements
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/typeElements.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EtypeElements.TypeElementsElements[] elements;

    public class TypeElementsElements {
        public int position;
        public int elementID;
    }
}
