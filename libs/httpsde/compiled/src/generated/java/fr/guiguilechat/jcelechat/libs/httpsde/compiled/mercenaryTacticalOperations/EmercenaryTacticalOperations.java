package fr.guiguilechat.jcelechat.libs.httpsde.compiled.mercenaryTacticalOperations;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.dungeons.Edungeons;

public class EmercenaryTacticalOperations
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/mercenaryTacticalOperations.schema.json";
    /**
     * PK field
     */
    public int dungeonID;
    public int anarchyImpact;
    public EmercenaryTacticalOperations.Localized description;
    public int developmentImpact;
    public int infomorphBonus;
    public EmercenaryTacticalOperations.Localized name;

    @Override
    public int hashCode() {
        return (int) dungeonID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EmercenaryTacticalOperations) obj).dungeonID == dungeonID;
    }

    public class Localized {
        public String de;
        public String en;
        public String es;
        public String fr;
        public String ja;
        public String ko;
        public String ru;
        public String zh;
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
}
