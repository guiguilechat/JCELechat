package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryAssemblyLines;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EindustryAssemblyLines
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/industryAssemblyLines.schema.json";
    /**
     * PK field
     */
    public int assemblyLineID;
    public int activityID;
    public BigDecimal baseCostMultiplier;
    public BigDecimal baseMaterialMultiplier;
    public BigDecimal baseTimeMultiplier;
    public String description;
    public Object[] detailsPerCategory;
    public Object[] detailsPerGroup;
    public Object[] detailsPerTypeList;
    public String name;
}
