package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrTierThresholds;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EskinrTierThresholds
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/skinrTierThresholds.schema.json";
    /**
     * PK field
     */
    public int infoBubbleGroupID;
    public EskinrTierThresholds.SkinrTierThresholdsTiers[] tiers;

    @Override
    public int hashCode() {
        return (int) infoBubbleGroupID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EskinrTierThresholds) obj).infoBubbleGroupID == infoBubbleGroupID;
    }

    public class SkinrTierThresholdsTiers {
        public int level;
        public int maxPoints;
    }
}
