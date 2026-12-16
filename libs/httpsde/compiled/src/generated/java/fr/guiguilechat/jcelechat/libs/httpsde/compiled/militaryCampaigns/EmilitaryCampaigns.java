package fr.guiguilechat.jcelechat.libs.httpsde.compiled.militaryCampaigns;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;

public class EmilitaryCampaigns
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/militaryCampaigns.schema.json";
    /**
     * PK field
     */
    public String campaignID;
    public EmilitaryCampaigns.Annotations annotations;
    public EmilitaryCampaigns.Issuer issuer;
    public EmilitaryCampaigns.Localized subtitle;
    public long targetProgress;
    public EmilitaryCampaigns.Localized title;

    @Override
    public int hashCode() {
        return campaignID.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EmilitaryCampaigns) obj).campaignID.equals(campaignID);
    }

    public class Annotations {
        public String aoCampaignCardButtonImage;
        public String backgroundVideoLoop;
        public String briefingBackground;
        public EmilitaryCampaigns.Localized briefingFailureDescription;
        public EmilitaryCampaigns.Localized briefingFailureHeader;
        public EmilitaryCampaigns.Localized briefingFinalWords;
        public String briefingForeground;
        public EmilitaryCampaigns.Localized briefingGoalDescription;
        public EmilitaryCampaigns.Localized briefingHeader;
        public String briefingMiddleground;
        public EmilitaryCampaigns.Localized briefingSuccessDescription;
        public EmilitaryCampaigns.Localized briefingSuccessHeader;
        public String campaignSet;
        public String dashboardAmbientBackground;
        public String dashboardBackground;
        public String dashboardForeground;
        public String dashboardMiddleground;
        public EmilitaryCampaigns.Localized finishedCampaignEnded;
        public EmilitaryCampaigns.Localized finishedFailureDescription;
        public EmilitaryCampaigns.Localized finishedResolutionStateFailure;
        public EmilitaryCampaigns.Localized finishedResolutionStateSuccess;
        public EmilitaryCampaigns.Localized finishedSuccessDescription;
        public String foregroundVideoIntro;
        public String foregroundVideoLoop;
        public String foregroundVideoOutro;
        public int mapFocusEntityID;
        public EmilitaryCampaigns.Localized mapHeader;
        public EmilitaryCampaigns.Localized mapSection1Paragraph;
        public EmilitaryCampaigns.Localized mapSection1Title;
        public EmilitaryCampaigns.Localized mapSection2Paragraph;
        public EmilitaryCampaigns.Localized mapSection2Title;
        public EmilitaryCampaigns.Localized mapSection3Paragraph;
        public EmilitaryCampaigns.Localized mapSection3Title;
        public EmilitaryCampaigns.Localized mapSubheader;
        public EmilitaryCampaigns.Localized mapTitle;
        public String middlegroundVideoIntro;
        public String middlegroundVideoLoop;
        public String middlegroundVideoOutro;
        public EmilitaryCampaigns.Localized presentingCharacterName;
        public EmilitaryCampaigns.Localized presentingCharacterSubtitle;
        public String presentingCharacterTexturePath;
        public String race;
        public String themePack;
        public String towCampaignCardButtonImage;
        public String achievementUUID;
        public EmilitaryCampaigns.Localized infoLabel;
        public EmilitaryCampaigns.Localized infoLabelHint;
        public int uiIndex;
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
}
