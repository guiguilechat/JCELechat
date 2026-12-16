package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryActivities;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EindustryActivities
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/industryActivities.schema.json";
    /**
     * PK field
     */
    public int activityID;
    public String description;
    public String name;

    @Override
    public int hashCode() {
        return (int) activityID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EindustryActivities) obj).activityID == activityID;
    }
}
