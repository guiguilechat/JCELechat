package fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Eicons
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/icons.schema.json";
    /**
     * PK field
     */
    public int iconID;
    public String iconFile;

    @Override
    public int hashCode() {
        return (int) iconID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((Eicons) obj).iconID == iconID;
    }
}
