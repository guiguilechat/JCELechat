package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaUnits;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EdogmaUnits
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/dogmaUnits.schema.json";
    /**
     * PK field
     */
    public int unitID;
    public EdogmaUnits.Localized description;
    public EdogmaUnits.Localized displayName;
    public String name;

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
