package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryInstallationTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EindustryInstallationTypes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/industryInstallationTypes.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EindustryInstallationTypes.IndustryInstallationTypesAssemblyLines[] assemblyLines;

    public class IndustryInstallationTypesAssemblyLines {
        public int assemblyLineID;
    }
}
