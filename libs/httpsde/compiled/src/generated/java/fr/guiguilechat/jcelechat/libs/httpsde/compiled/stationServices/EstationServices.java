package fr.guiguilechat.jcelechat.libs.httpsde.compiled.stationServices;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EstationServices
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/stationServices.schema.json";
    /**
     * PK field
     */
    public int serviceID;
    public EstationServices.Localized description;
    public EstationServices.Localized serviceName;

    @Override
    public int hashCode() {
        return (int) serviceID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EstationServices) obj).serviceID == serviceID;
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
