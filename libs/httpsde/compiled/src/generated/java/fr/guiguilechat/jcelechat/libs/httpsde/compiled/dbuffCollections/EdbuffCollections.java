package fr.guiguilechat.jcelechat.libs.httpsde.compiled.dbuffCollections;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.groups.Egroups;

public class EdbuffCollections
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/dbuffCollections.schema.json";
    /**
     * PK field
     */
    public int dbuffCollectionID;
    public String aggregateMode;
    public String developerDescription;
    public EdbuffCollections.Localized displayName;
    public EdbuffCollections.DbuffCollectionsItemModifiers[] itemModifiers;
    public EdbuffCollections.DbuffCollectionsLocationGroupModifiers[] locationGroupModifiers;
    public EdbuffCollections.DbuffCollectionsLocationModifiers[] locationModifiers;
    public EdbuffCollections.DbuffCollectionsLocationRequiredSkillModifiers[] locationRequiredSkillModifiers;
    public String operationName;
    public String showOutputValueInUI;

    @Override
    public int hashCode() {
        return (int) dbuffCollectionID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EdbuffCollections) obj).dbuffCollectionID == dbuffCollectionID;
    }

    public class DbuffCollectionsItemModifiers {
        public int dogmaAttributeID;
    }

    public class DbuffCollectionsLocationGroupModifiers {
        public int dogmaAttributeID;
        public int groupID;

        private volatile Egroups group;

        public Egroups group() {
            Egroups ret = this.group;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.group;
                    if (ret == null) {
                        ret = catalog().groups().byId(groupID);
                        this.group = ret;
                    }
                }
            }
            return ret;
        }
    }

    public class DbuffCollectionsLocationModifiers {
        public int dogmaAttributeID;
    }

    public class DbuffCollectionsLocationRequiredSkillModifiers {
        public int dogmaAttributeID;
        public int skillID;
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
