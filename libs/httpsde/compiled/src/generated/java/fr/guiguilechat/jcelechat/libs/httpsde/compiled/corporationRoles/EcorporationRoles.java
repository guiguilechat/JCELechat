package fr.guiguilechat.jcelechat.libs.httpsde.compiled.corporationRoles;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EcorporationRoles
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/corporationRoles.schema.json";
    /**
     * PK field
     */
    public int roleID;
    public EcorporationRoles.Localized description;
    public EcorporationRoles.Localized name;
    public int[] roleGroupIDs;
    public String shortName;

    @Override
    public int hashCode() {
        return (int) roleID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EcorporationRoles) obj).roleID == roleID;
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
