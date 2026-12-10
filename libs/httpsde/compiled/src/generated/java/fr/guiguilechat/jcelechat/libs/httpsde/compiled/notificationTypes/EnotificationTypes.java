package fr.guiguilechat.jcelechat.libs.httpsde.compiled.notificationTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EnotificationTypes
    extends ACataloged
{
    public int notificationTypeID;
    public EnotificationTypes.Localized displayName;
    public String internalName;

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
