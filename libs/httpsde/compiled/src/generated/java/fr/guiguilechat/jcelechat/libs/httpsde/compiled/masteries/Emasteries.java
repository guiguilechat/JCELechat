package fr.guiguilechat.jcelechat.libs.httpsde.compiled.masteries;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class Emasteries
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/masteries.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public Emasteries.MasteriesLevels[] levels;

    public class MasteriesLevels {
        public int level;
        public int[] certificateIDs;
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
