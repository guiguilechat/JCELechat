package fr.guiguilechat.jcelechat.libs.httpsde.compiled.graphics;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Egraphics
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/graphics.schema.json";
    /**
     * PK field
     */
    public int graphicID;
    public String graphicFile;
    public String iconFolder;
    public String sofFactionName;
    public String sofHullName;
    public String[] sofLayout;
    public int sofMaterialSetID;
    public String sofRaceName;

    @Override
    public int hashCode() {
        return (int) graphicID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((Egraphics) obj).graphicID == graphicID;
    }
}
