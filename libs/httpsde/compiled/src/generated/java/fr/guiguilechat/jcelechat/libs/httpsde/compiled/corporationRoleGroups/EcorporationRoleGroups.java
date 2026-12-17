package fr.guiguilechat.jcelechat.libs.httpsde.compiled.corporationRoleGroups;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EcorporationRoleGroups
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/corporationRoleGroups.schema.json";
    /**
     * PK field
     */
    public int roleGroupID;
    public String appliesTo;
    public String appliesToGrantable;
    public boolean isDivisional;
    public boolean isLocational;
    public EcorporationRoleGroups.Localized name;

    @Override
    public int hashCode() {
        return (int) roleGroupID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EcorporationRoleGroups) obj).roleGroupID == roleGroupID;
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
