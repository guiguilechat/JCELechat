package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrSlotNames;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EskinrSlotNames
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/skinrSlotNames.schema.json";
    /**
     * PK field
     */
    public int id;
    public String name;

    @Override
    public int hashCode() {
        return (int) id;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EskinrSlotNames) obj).id == id;
    }
}
