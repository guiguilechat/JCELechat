package fr.guiguilechat.jcelechat.libs.httpsde.compiled.skinMaterials;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EskinMaterials
    extends ACataloged
{
    public int skinMaterialID;
    public EskinMaterials.Localized displayName;
    public int materialSetID;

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
