package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skins;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Eskins
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/skins.schema.json";
    /**
     * PK field
     */
    public int skinID;
    public boolean allowCCPDevs;
    public String internalName;
    public boolean isStructureSkin;
    public int skinMaterialID;
    public int[] types;
    public boolean visibleSerenity;
    public boolean visibleTranquility;

    @Override
    public int hashCode() {
        return (int) skinID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((Eskins) obj).skinID == skinID;
    }
}
