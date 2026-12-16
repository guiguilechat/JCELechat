package fr.guiguilechat.jcelechat.libs.httpsde.compiled.translationLanguages;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EtranslationLanguages
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/translationLanguages.schema.json";
    /**
     * PK field
     */
    public String language;
    public String name;

    @Override
    public int hashCode() {
        return language.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EtranslationLanguages) obj).language.equals(language);
    }
}
