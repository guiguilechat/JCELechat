package fr.guiguilechat.jcelechat.libs.httpsde.compiled.corporationActivities;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EcorporationActivities
    extends ACataloged
{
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
