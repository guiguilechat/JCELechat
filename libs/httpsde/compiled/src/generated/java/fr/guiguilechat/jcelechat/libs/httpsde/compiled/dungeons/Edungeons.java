package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dungeons;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Edungeons
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/dungeons.schema.json";
    /**
     * PK field
     */
    public int dungeonID;
    public Object[] allowedShipsList;
    public int archetypeID;
    public Edungeons.Localized description;
    public int factionID;
    public Edungeons.Localized gameplayDescription;
    public Edungeons.Localized name;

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
}
