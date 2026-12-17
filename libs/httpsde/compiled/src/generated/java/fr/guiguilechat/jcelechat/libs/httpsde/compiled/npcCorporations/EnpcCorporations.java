package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcCorporations;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.factions.Efactions;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSolarSystems.EmapSolarSystems;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.races.Eraces;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EnpcCorporations
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/npcCorporations.schema.json";
    /**
     * PK field
     */
    public int corporationID;
    public int[] allowedMemberRaces;
    public int ceoID;
    public EnpcCorporations.NpcCorporationsCorporationTrades[] corporationTrades;
    public boolean deleted;
    public EnpcCorporations.Localized description;
    public EnpcCorporations.NpcCorporationsDivisions[] divisions;
    public int enemyID;
    public EnpcCorporations.NpcCorporationsExchangeRates[] exchangeRates;
    public String extent;
    public int factionID;
    public int friendID;
    public boolean hasPlayerPersonnelManager;
    public int iconID;
    public int initialPrice;
    public EnpcCorporations.NpcCorporationsInvestors[] investors;
    public int[] lpOfferTables;
    public int mainActivityID;
    public int memberLimit;
    public BigDecimal minSecurity;
    public int minimumJoinStanding;
    public EnpcCorporations.Localized name;
    public int raceID;
    public int secondaryActivityID;
    public boolean sendCharTerminationMessage;
    public long shares;
    public String size;
    public BigDecimal sizeFactor;
    public int solarSystemID;
    public int stationID;
    public BigDecimal taxRate;
    public String tickerName;
    public boolean uniqueName;

    @Override
    public int hashCode() {
        return (int) corporationID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EnpcCorporations) obj).corporationID == corporationID;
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

    public class NpcCorporationsCorporationTrades {
        public int typeID;
        public BigDecimal value;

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

    public class NpcCorporationsDivisions {
        public int divisionID;
        public int divisionNumber;
        public int leaderID;
        public int size;
    }

    public class NpcCorporationsExchangeRates {
        public int corporationID;
        public BigDecimal rate;
    }

    public class NpcCorporationsInvestors {
        public int corporationID;
        public int shares;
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

    private volatile EmapSolarSystems solarSystem;

    public EmapSolarSystems solarSystem() {
        EmapSolarSystems ret = this.solarSystem;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.solarSystem;
                if (ret == null) {
                    ret = catalog().mapSolarSystems().byId(solarSystemID);
                    this.solarSystem = ret;
                }
            }
        }
        return ret;
    }
}
