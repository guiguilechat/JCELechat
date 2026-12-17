package fr.guiguilechat.jcelechat.libs.httpsde.compiled.missions;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.dungeons.Edungeons;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;

public class Emissions
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/missions.schema.json";
    /**
     * PK field
     */
    public int missionID;
    public int agentTypeID;
    public int corporationID;
    public Emissions.MissionsCourierMission courierMission;
    public int expirationTime;
    public Emissions.MissionsExtraStandings[] extraStandings;
    public int factionID;
    public boolean hasStandingRewards;
    public int initialAgentGiftQuantity;
    public int initialAgentGiftTypeID;
    public Emissions.MissionsKillMission killMission;
    public Emissions.MissionsMessages[] messages;
    public Emissions.MissionsMissionRewards missionRewards;
    public Emissions.Localized name;

    @Override
    public int hashCode() {
        return (int) missionID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((Emissions) obj).missionID == missionID;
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

    public class MissionsCourierMission {
        public int objectiveQuantity;
        public boolean objectiveSingleton;
        public int objectiveTypeID;
    }

    public class MissionsExtraStandings {
        public int factionID;
        public BigDecimal standing;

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

    public class MissionsKillMission {
        public int dropItemInMissionContainer;
        public int dungeonID;
        public int objectiveQuantity;
        public int objectiveTypeID;

        private volatile Edungeons dungeon;

        public Edungeons dungeon() {
            Edungeons ret = this.dungeon;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.dungeon;
                    if (ret == null) {
                        ret = catalog().dungeons().byId(dungeonID);
                        this.dungeon = ret;
                    }
                }
            }
            return ret;
        }
    }

    public class MissionsMessages {
        public String kind;
        public Emissions.Localized text;
    }

    public class MissionsMissionRewards {
        public Emissions.MissionsMissionRewardsBonusReward bonusReward;
        public int bonusTimeInterval;
        public Emissions.MissionsMissionRewardsReward reward;
    }

    public class MissionsMissionRewardsBonusReward {
        public int rewardQuantity;
        public int rewardTypeID;
    }

    public class MissionsMissionRewardsReward {
        public int rewardQuantity;
        public int rewardTypeID;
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
}
