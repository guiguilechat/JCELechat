package fr.guiguilechat.jcelechat.libs.httpsde.compiled.shipTreeElements;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EshipTreeElements
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/shipTreeElements.schema.json";
    /**
     * PK field
     */
    public int elementID;
    public EshipTreeElements.Localized description;
    public String icon;
    public EshipTreeElements.Localized name;

    @Override
    public int hashCode() {
        return (int) elementID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EshipTreeElements) obj).elementID == elementID;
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
