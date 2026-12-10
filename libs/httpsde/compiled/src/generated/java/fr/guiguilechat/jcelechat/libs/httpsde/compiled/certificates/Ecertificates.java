package fr.guiguilechat.jcelechat.libs.httpsde.compiled.certificates;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Ecertificates
    extends ACataloged
{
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
}
