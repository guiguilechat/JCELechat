package fr.guiguilechat.jcelechat.libs.httpsde.compiled._sde;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class E_sde
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/_sde.schema.json";
    /**
     * PK field
     */
    public String key;
    public long buildNumber;
    public String releaseDate;

    @Override
    public int hashCode() {
        return key.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((E_sde) obj).key.equals(key);
    }
}
