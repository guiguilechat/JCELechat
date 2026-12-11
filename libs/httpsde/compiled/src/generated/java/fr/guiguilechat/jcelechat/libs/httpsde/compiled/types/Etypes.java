package fr.guiguilechat.jcelechat.libs.httpsde.compiled.types;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.groups.Egroups;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;

public class Etypes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/types.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public BigDecimal basePrice;
    public BigDecimal capacity;
    public Etypes.Localized description;
    public int factionID;
    public int graphicID;
    public int groupID;
    public int iconID;
    public boolean isDynamicType;
    public boolean isRepackable;
    public BigDecimal mass;
    public int marketGroupID;
    public int metaGroupID;
    public int metaLevel;
    public Etypes.Localized name;
    public BigDecimal packagedVolume;
    public int portionSize;
    public boolean published;
    public int raceID;
    public BigDecimal radius;
    public int shipTreeGroupID;
    public int soundID;
    public int techLevel;
    public int variationParentTypeID;
    public BigDecimal volume;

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

    private volatile Efactions faction;

    public Efactions faction() {
        Efactions ret = this.faction;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.faction;
                if (ret == null) {
                    ret = catalog().factions().byId(factionID);
                    this.faction = ret;
                }
            }
        }
        return ret;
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
