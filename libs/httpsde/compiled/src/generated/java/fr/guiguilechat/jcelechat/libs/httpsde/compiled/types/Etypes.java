package fr.guiguilechat.jcelechat.libs.httpsde.compiled.types;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Etypes
    extends ACataloged
{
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
}
