package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryModifierSources;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EindustryModifierSources
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/industryModifierSources.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EindustryModifierSources.Activity copying;
    public EindustryModifierSources.Activity invention;
    public EindustryModifierSources.ManufacturingActivity manufacturing;
    public EindustryModifierSources.ReactionActivity reaction;
    public EindustryModifierSources.Activity researchMaterial;
    public EindustryModifierSources.Activity researchTime;

    @Override
    public int hashCode() {
        return (int) typeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EindustryModifierSources) obj).typeID == typeID;
    }

    public class Activity {
        public EindustryModifierSources.Modifier[] cost;
        public EindustryModifierSources.Modifier[] time;
    }

    public class FilteredModifier {
        public int dogmaAttributeID;
        public int filterID;
    }

    public class ManufacturingActivity {
        public EindustryModifierSources.Modifier[] cost;
        public EindustryModifierSources.FilteredModifier[] material;
        public EindustryModifierSources.FilteredModifier[] time;
    }

    public class Modifier {
        public int dogmaAttributeID;
    }

    public class ReactionActivity {
        public EindustryModifierSources.FilteredModifier[] material;
        public EindustryModifierSources.FilteredModifier[] time;
    }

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
