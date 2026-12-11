package fr.guiguilechat.jcelechat.libs.httpsde.compiled.corporationActivities;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EcorporationActivities
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/corporationActivities.schema.json";
    /**
     * PK field
     */
    public int activityID;
    public EcorporationActivities.Localized name;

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
