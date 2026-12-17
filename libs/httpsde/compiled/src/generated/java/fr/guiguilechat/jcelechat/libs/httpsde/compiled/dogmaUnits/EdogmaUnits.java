package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaUnits;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EdogmaUnits
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/dogmaUnits.schema.json";
    /**
     * PK field
     */
    public int unitID;
    public EdogmaUnits.Localized description;
    public EdogmaUnits.Localized displayName;
    public String name;

    @Override
    public int hashCode() {
        return (int) unitID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EdogmaUnits) obj).unitID == unitID;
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
