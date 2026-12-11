package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dbuffCollections;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EdbuffCollections
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/dbuffCollections.schema.json";
    /**
     * PK field
     */
    public int dbuffCollectionID;
    public String aggregateMode;
    public String developerDescription;
    public EdbuffCollections.Localized displayName;
    public Object[] itemModifiers;
    public Object[] locationGroupModifiers;
    public Object[] locationModifiers;
    public Object[] locationRequiredSkillModifiers;
    public String operationName;
    public String showOutputValueInUI;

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
