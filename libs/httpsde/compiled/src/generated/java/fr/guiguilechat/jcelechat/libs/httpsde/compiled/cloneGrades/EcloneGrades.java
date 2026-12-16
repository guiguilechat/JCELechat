package fr.guiguilechat.jcelechat.libs.httpsde.compiled.cloneGrades;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EcloneGrades
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/cloneGrades.schema.json";
    /**
     * PK field
     */
    public int cloneGradeID;
    public String name;
    public EcloneGrades.CloneGradesSkills[] skills;

    @Override
    public int hashCode() {
        return (int) cloneGradeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EcloneGrades) obj).cloneGradeID == cloneGradeID;
    }

    public class CloneGradesSkills {
        public int typeID;
        public int level;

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
}
