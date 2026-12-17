package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcCorporationDivisions;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EnpcCorporationDivisions
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/npcCorporationDivisions.schema.json";
    /**
     * PK field
     */
    public int divisionID;
    public EnpcCorporationDivisions.Localized description;
    public String displayName;
    public String internalName;
    public EnpcCorporationDivisions.Localized leaderTypeName;
    public EnpcCorporationDivisions.Localized name;

    @Override
    public int hashCode() {
        return (int) divisionID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EnpcCorporationDivisions) obj).divisionID == divisionID;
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
