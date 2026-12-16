package fr.guiguilechat.jcelechat.libs.httpsde.compiled.types;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.groups.Egroups;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.marketGroups.EmarketGroups;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.metaGroups.EmetaGroups;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.races.Eraces;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.shipTreeGroups.EshipTreeGroups;

public class Etypes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/types.schema.json";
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

    @Override
    public int hashCode() {
        return (int) typeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((Etypes) obj).typeID == typeID;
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

    private volatile EmarketGroups marketGroup;

    public EmarketGroups marketGroup() {
        EmarketGroups ret = this.marketGroup;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.marketGroup;
                if (ret == null) {
                    ret = catalog().marketGroups().byId(marketGroupID);
                    this.marketGroup = ret;
                }
            }
        }
        return ret;
    }

    private volatile EmetaGroups metaGroup;

    public EmetaGroups metaGroup() {
        EmetaGroups ret = this.metaGroup;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.metaGroup;
                if (ret == null) {
                    ret = catalog().metaGroups().byId(metaGroupID);
                    this.metaGroup = ret;
                }
            }
        }
        return ret;
    }

    private volatile Eraces race;

    public Eraces race() {
        Eraces ret = this.race;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.race;
                if (ret == null) {
                    ret = catalog().races().byId(raceID);
                    this.race = ret;
                }
            }
        }
        return ret;
    }

    private volatile EshipTreeGroups shipTreeGroup;

    public EshipTreeGroups shipTreeGroup() {
        EshipTreeGroups ret = this.shipTreeGroup;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.shipTreeGroup;
                if (ret == null) {
                    ret = catalog().shipTreeGroups().byId(shipTreeGroupID);
                    this.shipTreeGroup = ret;
                }
            }
        }
        return ret;
    }

    private volatile Etypes variationParentType;

    public Etypes variationParentType() {
        Etypes ret = this.variationParentType;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.variationParentType;
                if (ret == null) {
                    ret = catalog().types().byId(variationParentTypeID);
                    this.variationParentType = ret;
                }
            }
        }
        return ret;
    }
}
