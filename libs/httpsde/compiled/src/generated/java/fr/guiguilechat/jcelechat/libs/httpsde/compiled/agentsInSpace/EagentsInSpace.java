package fr.guiguilechat.jcelechat.libs.httpsde.compiled.agentsInSpace;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.dungeons.Edungeons;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSolarSystems.EmapSolarSystems;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcCharacters.EnpcCharacters;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EagentsInSpace
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/agentsInSpace.schema.json";
    /**
     * PK field
     */
    public int agentID;
    public int dungeonID;
    public int solarSystemID;
    public int spawnPointID;
    public int typeID;

    @Override
    public int hashCode() {
        return (int) agentID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EagentsInSpace) obj).agentID == agentID;
    }

    private volatile EnpcCharacters agent;

    public EnpcCharacters agent() {
        EnpcCharacters ret = this.agent;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.agent;
                if (ret == null) {
                    ret = catalog().npcCharacters().byId(agentID);
                    this.agent = ret;
                }
            }
        }
        return ret;
    }

    private volatile Edungeons dungeon;

    public Edungeons dungeon() {
        Edungeons ret = this.dungeon;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.dungeon;
                if (ret == null) {
                    ret = catalog().dungeons().byId(dungeonID);
                    this.dungeon = ret;
                }
            }
        }
        return ret;
    }

    private volatile EmapSolarSystems solarSystem;

    public EmapSolarSystems solarSystem() {
        EmapSolarSystems ret = this.solarSystem;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.solarSystem;
                if (ret == null) {
                    ret = catalog().mapSolarSystems().byId(solarSystemID);
                    this.solarSystem = ret;
                }
            }
        }
        return ret;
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
