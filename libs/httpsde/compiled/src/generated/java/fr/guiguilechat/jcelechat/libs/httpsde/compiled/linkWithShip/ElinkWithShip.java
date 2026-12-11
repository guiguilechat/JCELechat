package fr.guiguilechat.jcelechat.libs.httpsde.compiled.linkWithShip;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class ElinkWithShip
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/linkWithShip.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public boolean applyPvpFlag;
    public boolean canRelink;
    public BigDecimal characterEnergyCost;
    public int dbuffPostLinkDuration;
    public ElinkWithShip.LinkWithShipDbuffs[] dbuffs;
    public boolean generateCynoInhibitor;
    public boolean keepDbuffDurationOnLinkBreak;
    public int linkDuration;
    public int linkEffectGraphicIDOverride;
    public int linkableShipTypeListID;
    public int maxLinkRange;
    public boolean omegaOnly;
    public BigDecimal solarsystemInterferenceCost;

    public class LinkWithShipDbuffs {
        public int dbuffID;
        public BigDecimal value;
    }
}
