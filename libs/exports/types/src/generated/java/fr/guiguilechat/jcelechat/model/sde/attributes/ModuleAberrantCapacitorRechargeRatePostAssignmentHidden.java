package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.RealAttribute;


/**
 * Amount of time taken to fully recharge the capacitor.
 * This is a HIDDEN postAssignment Attribute - We need to do some bad things to get a 0.88x multiplier to be a 0.64x multiplier. This seemed to be the cleanest way without dividing the number by 1.375 or making a new dogma attribute with postPercentage that wouldn't be as strong. This is probably the easiest way to not confuse future game designers and balancers
 */
public class ModuleAberrantCapacitorRechargeRatePostAssignmentHidden
    extends RealAttribute
{
    public static final ModuleAberrantCapacitorRechargeRatePostAssignmentHidden INSTANCE = new ModuleAberrantCapacitorRechargeRatePostAssignmentHidden();

    @Override
    public int getId() {
        return  6557;
    }

    @Override
    public boolean getHighIsGood() {
        return false;
    }

    @Override
    public Number getDefaultValue() {
        return  1.0;
    }

    @Override
    public boolean getPublished() {
        return false;
    }

    @Override
    public boolean getStackable() {
        return true;
    }

    @Override
    public String toString() {
        return "ModuleAberrantCapacitorRechargeRatePostAssignmentHidden";
    }
}
