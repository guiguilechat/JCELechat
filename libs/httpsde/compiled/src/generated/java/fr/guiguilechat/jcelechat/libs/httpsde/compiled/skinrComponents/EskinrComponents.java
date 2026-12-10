package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinrComponents;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EskinrComponents
    extends ACataloged
{
    public int componentID;
    public Object[] associatedTypeIds;
    public int category;
    public String finish;
    public String iconFile;
    public EskinrComponents.Localized name;
    public String projectionTypeU;
    public String projectionTypeV;
    public boolean published;
    public int rarity;
    public String resourceFile;
    public EskinrComponents.SkinrComponentsSequenceBinder sequenceBinder;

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

    public class SkinrComponentsSequenceBinder {
        public int count;
        public int itemTypeID;
    }
}
