package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryTargetFilters;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EindustryTargetFilters
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/industryTargetFilters.schema.json";
    /**
     * PK field
     */
    public int targetFilterID;
    public int[] categoryIDs;
    public int[] groupIDs;
    public String name;
}
