package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinLicenses;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EskinLicenses
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/skinLicenses.schema.json";
    /**
     * PK field
     */
    public int licenseTypeID;
    public int duration;
    public boolean isSingleUse;
    public int skinID;

    @Override
    public int hashCode() {
        return (int) licenseTypeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EskinLicenses) obj).licenseTypeID == licenseTypeID;
    }
}
