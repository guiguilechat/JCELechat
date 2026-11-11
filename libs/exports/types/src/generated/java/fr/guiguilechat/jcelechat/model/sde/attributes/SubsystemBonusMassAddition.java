package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.RealAttribute;


public class SubsystemBonusMassAddition
    extends RealAttribute
{
    public static final SubsystemBonusMassAddition INSTANCE = new SubsystemBonusMassAddition();

    @Override
    public int getId() {
        return  3328;
    }

    @Override
    public boolean getHighIsGood() {
        return true;
    }

    @Override
    public Number getDefaultValue() {
        return  0.0;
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
        return "SubsystemBonusMassAddition";
    }
}
