package fr.guiguilechat.jcelechat.libs.httpsde.compiled.compressibleTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EcompressibleTypes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/compressibleTypes.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public int compressedTypeID;

    @Override
    public int hashCode() {
        return (int) typeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EcompressibleTypes) obj).typeID == typeID;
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

    private volatile Etypes compressedType;

    public Etypes compressedType() {
        Etypes ret = this.compressedType;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.compressedType;
                if (ret == null) {
                    ret = catalog().types().byId(compressedTypeID);
                    this.compressedType = ret;
                }
            }
        }
        return ret;
    }
}
