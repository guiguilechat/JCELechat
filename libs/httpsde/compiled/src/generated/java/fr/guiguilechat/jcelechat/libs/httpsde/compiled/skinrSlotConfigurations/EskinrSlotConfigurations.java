package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlotConfigurations;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EskinrSlotConfigurations
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/skinrSlotConfigurations.schema.json";
    /**
     * PK field
     */
    public int id;
    public boolean allowAllShips;
    public int[] config;
    public String name;
    public int priority;
    public int[] ships;

    @Override
    public int hashCode() {
        return (int) id;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EskinrSlotConfigurations) obj).id == id;
    }
}
