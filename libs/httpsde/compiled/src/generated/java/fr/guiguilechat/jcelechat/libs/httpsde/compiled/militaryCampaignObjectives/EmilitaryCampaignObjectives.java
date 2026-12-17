package fr.guiguilechat.jcelechat.libs.httpsde.compiled.militaryCampaignObjectives;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;

public class EmilitaryCampaignObjectives
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/militaryCampaignObjectives.schema.json";
    /**
     * PK field
     */
    public String objectiveID;
    public EmilitaryCampaignObjectives.Annotations annotations;
    public String campaignID;
    public String careerPath;
    public String[] contentTags;
    public EmilitaryCampaignObjectives.Configuration contributionMethodConfiguration;
    public EmilitaryCampaignObjectives.Issuer issuer;
    public long maxProgressPerParticipant;
    public long presentingCharacterID;
    public EmilitaryCampaignObjectives.Rewards rewards;
    public EmilitaryCampaignObjectives.Localized subtitle;
    public long targetProgress;
    public EmilitaryCampaignObjectives.Localized title;

    @Override
    public int hashCode() {
        return objectiveID.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EmilitaryCampaignObjectives) obj).objectiveID.equals(objectiveID);
    }

    public class Annotations {
        public int requiredEnlistmentWithFactionID;
        public EmilitaryCampaignObjectives.Localized restrictionTooltip;
        public EmilitaryCampaignObjectives.Localized warning1;
        public EmilitaryCampaignObjectives.Localized warning2;
        public EmilitaryCampaignObjectives.Localized warning3;
        public EmilitaryCampaignObjectives.Localized warning4;
        public EmilitaryCampaignObjectives.Localized warning5;
        public EmilitaryCampaignObjectives.Localized warning6;
    }

    public class Configuration {
        public String name;
        public EmilitaryCampaignObjectives.Parameter[] parameters;
    }

    public class Issuer {
        public int allianceID;
        public long characterID;
        public int corporationID;
        public int factionID;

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

    public class Matcher {
        public EmilitaryCampaignObjectives.MatcherValues[] values;
    }

    public class MatcherValues {
        public String valueType;
        public String[] values;
    }

    public class Parameter {
        public String key;
        public EmilitaryCampaignObjectives.Matcher matcher;
    }

    public class Reward {
        public long amountPerInterval;
        public EmilitaryCampaignObjectives.Issuer issuer;
        public int progressInterval;
    }

    public class Rewards {
        public EmilitaryCampaignObjectives.Reward isk;
        public EmilitaryCampaignObjectives.Reward lp;
        public EmilitaryCampaignObjectives.Standing standing;
    }

    public class Standing {
        public BigDecimal gainPercentPerInterval;
        public EmilitaryCampaignObjectives.Issuer issuer;
        public int progressInterval;
    }
}
