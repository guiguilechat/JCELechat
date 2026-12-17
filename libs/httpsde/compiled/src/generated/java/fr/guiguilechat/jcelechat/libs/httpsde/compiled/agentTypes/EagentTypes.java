package fr.guiguilechat.jcelechat.libs.httpsde.compiled.agentTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EagentTypes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/agentTypes.schema.json";
    /**
     * PK field
     */
    public int agentTypeID;
    public String name;

    @Override
    public int hashCode() {
        return (int) agentTypeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EagentTypes) obj).agentTypeID == agentTypeID;
    }
}
