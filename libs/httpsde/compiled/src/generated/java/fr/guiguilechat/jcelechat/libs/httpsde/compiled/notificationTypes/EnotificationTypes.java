package fr.guiguilechat.jcelechat.libs.httpsde.compiled.notificationTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EnotificationTypes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/notificationTypes.schema.json";
    /**
     * PK field
     */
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
