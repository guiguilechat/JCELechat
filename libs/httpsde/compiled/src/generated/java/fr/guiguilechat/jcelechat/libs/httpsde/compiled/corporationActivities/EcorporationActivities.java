package fr.guiguilechat.jcelechat.libs.httpsde.compiled.corporationActivities;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EcorporationActivities
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/corporationActivities.schema.json";
    /**
     * PK field
     */
    public int activityID;
    public EcorporationActivities.Localized name;

    @Override
    public int hashCode() {
        return (int) activityID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EcorporationActivities) obj).activityID == activityID;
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
}
