package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeElements;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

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
