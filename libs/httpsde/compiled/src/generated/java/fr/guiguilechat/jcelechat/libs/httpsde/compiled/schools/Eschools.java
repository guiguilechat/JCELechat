package fr.guiguilechat.jcelechat.libs.httpsde.compiled.schools;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Eschools
    extends ACataloged
{
    public int schoolID;
    public Object[] careerAgents;
    public int careerID;
    public Eschools.Localized characterDescription;
    public int corporationID;
    public Eschools.Localized description;
    public int iconID;
    public boolean isStarterSpaceSchool;
    public Eschools.Localized name;
    public int raceID;
    public Object[] startingStations;
    public Eschools.Localized title;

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
