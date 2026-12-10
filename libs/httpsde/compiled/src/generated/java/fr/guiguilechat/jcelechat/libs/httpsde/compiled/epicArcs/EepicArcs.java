package fr.guiguilechat.jcelechat.libs.httpsde.compiled.epicArcs;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EepicArcs
    extends ACataloged
{
    public int epicArcID;
    public int arcRestartInterval;
    public int factionID;
    public int iconID;
    public Object[] missions;
    public EepicArcs.Localized name;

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
