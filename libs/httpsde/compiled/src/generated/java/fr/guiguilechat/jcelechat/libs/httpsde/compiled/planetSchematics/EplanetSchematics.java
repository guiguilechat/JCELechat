package fr.guiguilechat.jcelechat.libs.httpsde.compiled.planetSchematics;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EplanetSchematics
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/planetSchematics.schema.json";
    /**
     * PK field
     */
    public int schematicID;
    public int cycleTime;
    public EplanetSchematics.Localized name;
    public Object[] pins;
    public Object[] types;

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
