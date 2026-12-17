package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.RealAttribute;


/**
 * Overload bonus per counted Cryostorm module. Multiplied by rigSetCryostormBonus, then added to rigCryostormOverloadBonus.
 */
public class RigCryostormOverloadBonusPerModule
    extends RealAttribute
{
    public static final RigCryostormOverloadBonusPerModule INSTANCE = new RigCryostormOverloadBonusPerModule();

    @Override
    public int getId() {
        return 6542;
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
        return false;
    }

    @Override
    public boolean getStackable() {
        return true;
    }

    @Override
    public String toString() {
        return "RigCryostormOverloadBonusPerModule";
    }
}
