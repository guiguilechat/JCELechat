package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeBonus;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.dogmaUnits.EdogmaUnits;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EtypeBonus
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/typeBonus.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public int iconID;
    public EtypeBonus.TypeBonusMiscBonuses[] miscBonuses;
    public EtypeBonus.Bonus[] roleBonuses;
    public EtypeBonus.TypeBonusTypes[] types;

    @Override
    public int hashCode() {
        return (int) typeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EtypeBonus) obj).typeID == typeID;
    }

    public class Bonus {
        public BigDecimal bonus;
        public EtypeBonus.Localized bonusText;
        public int importance;
        public int unitID;

        private volatile EdogmaUnits unit;

        public EdogmaUnits unit() {
            EdogmaUnits ret = this.unit;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.unit;
                    if (ret == null) {
                        ret = catalog().dogmaUnits().byId(unitID);
                        this.unit = ret;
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

    public class TypeBonusMiscBonuses {
        public BigDecimal bonus;
        public EtypeBonus.Localized bonusText;
        public int importance;
        public boolean isPositive;
        public int unitID;

        private volatile EdogmaUnits unit;

        public EdogmaUnits unit() {
            EdogmaUnits ret = this.unit;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.unit;
                    if (ret == null) {
                        ret = catalog().dogmaUnits().byId(unitID);
                        this.unit = ret;
                    }
                }
            }
            return ret;
        }
    }

    public class TypeBonusTypes {
        public int typeID;
        public EtypeBonus.Bonus[] bonuses;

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

    private volatile Eicons icon;

    public Eicons icon() {
        Eicons ret = this.icon;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.icon;
                if (ret == null) {
                    ret = catalog().icons().byId(iconID);
                    this.icon = ret;
                }
            }
        }
        return ret;
    }
}
