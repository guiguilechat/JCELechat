package fr.guiguilechat.jcelechat.libs.httpsde.compiled.characterTitles;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EcharacterTitles
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/characterTitles.schema.json";
    /**
     * PK field
     */
    public String titleID;
    public EcharacterTitles.Localized name;

    @Override
    public int hashCode() {
        return titleID.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EcharacterTitles) obj).titleID.equals(titleID);
    }

    public class Localized {
        public String de;
        public String en;
        public String es;
        public String fr;
        public String ja;
        public String ko;
        public String ru;
        public String zh;
    }
}
