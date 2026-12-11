package fr.guiguilechat.jcelechat.libs.httpsde.compiled.masteries;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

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
}
