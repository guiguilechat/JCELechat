package fr.guiguilechat.jcelechat.libs.httpsde.compiled.archetypes;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Earchetypes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/archetypes.schema.json";
    /**
     * PK field
     */
    public int archetypeID;
    public Earchetypes.Localized description;
    public Earchetypes.Localized title;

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
