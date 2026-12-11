package fr.guiguilechat.jcelechat.libs.httpsde.compiled.agentsInSpace;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EagentsInSpace
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/agentsInSpace.schema.json";
    /**
     * PK field
     */
    public int agentID;
    public int dungeonID;
    public int solarSystemID;
    public int spawnPointID;
    public int typeID;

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
