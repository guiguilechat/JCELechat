package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryModifierSources;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EindustryModifierSources
    extends ACataloged
{
    public int typeID;
    public EindustryModifierSources.Activity copying;
    public EindustryModifierSources.Activity invention;
    public EindustryModifierSources.ManufacturingActivity manufacturing;
    public EindustryModifierSources.ReactionActivity reaction;
    public EindustryModifierSources.Activity researchMaterial;
    public EindustryModifierSources.Activity researchTime;

    public class Activity {
        public Object[] cost;
        public Object[] time;
    }

    public class ManufacturingActivity {
        public Object[] cost;
        public Object[] material;
        public Object[] time;
    }

    public class ReactionActivity {
        public Object[] material;
        public Object[] time;
    }
}
