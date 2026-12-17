package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.RealAttribute;


public class RigCryostormOverloadBonus
    extends RealAttribute
{
    public static final RigCryostormOverloadBonus INSTANCE = new RigCryostormOverloadBonus();

    @Override
    public int getId() {
        return 6543;
    }

    @Override
    public boolean getHighIsGood() {
        return true;
    }

    @Override
    public Number getDefaultValue() {
        return 0.0;
    }

    @Override
    public boolean getPublished() {
        return true;
    }

    @Override
    public boolean getStackable() {
        return true;
    }

    @Override
    public String toString() {
        return "RigCryostormOverloadBonus";
    }
}
