package fr.guiguilechat.jcelechat.libs.httpsde.compiled.stationServices;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EstationServices
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/stationServices.schema.json";
    /**
     * PK field
     */
    public int serviceID;
    public EstationServices.Localized description;
    public EstationServices.Localized serviceName;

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
