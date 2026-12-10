package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponentRarities;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EskinrComponentRarities
    extends ACataloged
{
    public int rarityID;
    public EskinrComponentRarities.Localized name;
    public int rank;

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
