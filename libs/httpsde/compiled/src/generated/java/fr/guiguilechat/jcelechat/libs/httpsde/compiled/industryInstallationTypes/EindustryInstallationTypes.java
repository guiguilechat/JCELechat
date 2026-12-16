package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryInstallationTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EindustryInstallationTypes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/industryInstallationTypes.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EindustryInstallationTypes.IndustryInstallationTypesAssemblyLines[] assemblyLines;

    @Override
    public int hashCode() {
        return (int) typeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EindustryInstallationTypes) obj).typeID == typeID;
    }

    public class IndustryInstallationTypesAssemblyLines {
        public int assemblyLineID;
    }

    private volatile Etypes type;

    public Etypes type() {
        Etypes ret = this.type;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.type;
                if (ret == null) {
                    ret = catalog().types().byId(typeID);
                    this.type = ret;
                }
            }
        }
        return ret;
    }
}
