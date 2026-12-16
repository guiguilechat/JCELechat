package fr.guiguilechat.jcelechat.libs.httpsde.compiled.certificates;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.groups.Egroups;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class Ecertificates
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/certificates.schema.json";
    /**
     * PK field
     */
    public int certificateID;
    public Ecertificates.Localized description;
    public int groupID;
    public Ecertificates.Localized name;
    public int[] recommendedFor;
    public Ecertificates.CertificatesSkillTypes[] skillTypes;

    @Override
    public int hashCode() {
        return (int) certificateID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((Ecertificates) obj).certificateID == certificateID;
    }

    public class CertificatesSkillTypes {
        public int typeID;
        public int advanced;
        public int basic;
        public int elite;
        public int improved;
        public int standard;

        private volatile Etypes type;

        public Etypes type() {
            Etypes ret = this.type;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.type;
                    if (ret == null) {
                        ret = catalog().types().byId(typeID);
                        this.type = ret;
                    }
                }
            }
            return ret;
        }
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
