package fr.guiguilechat.jcelechat.libs.httpsde.compiled.npcCorporations;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EnpcCorporations
    extends ACataloged
{
    public int corporationID;
    public Object[] allowedMemberRaces;
    public int ceoID;
    public Object[] corporationTrades;
    public boolean deleted;
    public EnpcCorporations.Localized description;
    public Object[] divisions;
    public int enemyID;
    public Object[] exchangeRates;
    public String extent;
    public int factionID;
    public int friendID;
    public boolean hasPlayerPersonnelManager;
    public int iconID;
    public int initialPrice;
    public Object[] investors;
    public Object[] lpOfferTables;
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
