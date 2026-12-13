package fr.guiguilechat.jcelechat.libs.httpsde.compiled.systemDbuffEmitters;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EsystemDbuffEmitters
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/systemDbuffEmitters.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EsystemDbuffEmitters.SystemDbuffEmittersDbuffs[] dbuffs;
    public int duration;
    public boolean excludeProtected;
    public int interval;

    public class SystemDbuffEmittersDbuffs {
        public int dbuffCollectionID;
        public BigDecimal value;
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
