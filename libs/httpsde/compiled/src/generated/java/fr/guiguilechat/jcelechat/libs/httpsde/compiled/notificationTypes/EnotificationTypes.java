package fr.guiguilechat.jcelechat.libs.httpsde.compiled.notificationTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EnotificationTypes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/notificationTypes.schema.json";
    /**
     * PK field
     */
    public int notificationTypeID;
    public EnotificationTypes.Localized displayName;
    public String internalName;

    @Override
    public int hashCode() {
        return (int) notificationTypeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EnotificationTypes) obj).notificationTypeID == notificationTypeID;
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
