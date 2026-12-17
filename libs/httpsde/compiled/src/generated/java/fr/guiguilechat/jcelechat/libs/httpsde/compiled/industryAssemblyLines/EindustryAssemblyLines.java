package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryAssemblyLines;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.categories.Ecategories;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.groups.Egroups;

public class EindustryAssemblyLines
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/industryAssemblyLines.schema.json";
    /**
     * PK field
     */
    public int assemblyLineID;
    public int activityID;
    public BigDecimal baseCostMultiplier;
    public BigDecimal baseMaterialMultiplier;
    public BigDecimal baseTimeMultiplier;
    public String description;
    public EindustryAssemblyLines.IndustryAssemblyLinesDetailsPerCategory[] detailsPerCategory;
    public EindustryAssemblyLines.IndustryAssemblyLinesDetailsPerGroup[] detailsPerGroup;
    public EindustryAssemblyLines.IndustryAssemblyLinesDetailsPerTypeList[] detailsPerTypeList;
    public String name;

    @Override
    public int hashCode() {
        return (int) assemblyLineID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EindustryAssemblyLines) obj).assemblyLineID == assemblyLineID;
    }

    public class IndustryAssemblyLinesDetailsPerCategory {
        public int categoryID;
        public BigDecimal costMultiplier;
        public BigDecimal materialMultiplier;
        public BigDecimal timeMultiplier;

        private volatile Ecategories category;

        public Ecategories category() {
            Ecategories ret = this.category;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.category;
                    if (ret == null) {
                        ret = catalog().categories().byId(categoryID);
                        this.category = ret;
                    }
                }
            }
            return ret;
        }
    }

    public class IndustryAssemblyLinesDetailsPerGroup {
        public BigDecimal costMultiplier;
        public int groupID;
        public BigDecimal materialMultiplier;
        public BigDecimal timeMultiplier;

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

    public class IndustryAssemblyLinesDetailsPerTypeList {
        public BigDecimal materialMultiplier;
        public BigDecimal timeMultiplier;
        public int typeListID;
    }
}
