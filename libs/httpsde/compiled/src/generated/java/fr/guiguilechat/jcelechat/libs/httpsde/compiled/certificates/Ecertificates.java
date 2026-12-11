package fr.guiguilechat.jcelechat.libs.httpsde.compiled.certificates;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.groups.Egroups;

public class Ecertificates
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/certificates.schema.json";
    /**
     * PK field
     */
    public int certificateID;
    public Ecertificates.Localized description;
    public int groupID;
    public Ecertificates.Localized name;
    public Object[] recommendedFor;
    public Object[] skillTypes;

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
