package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrTierThresholds;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EskinrTierThresholds
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/skinrTierThresholds.schema.json";
    /**
     * PK field
     */
    public int infoBubbleGroupID;
    public EskinrTierThresholds.SkinrTierThresholdsTiers[] tiers;

    public class SkinrTierThresholdsTiers {
        public int level;
        public int maxPoints;
    }
}
