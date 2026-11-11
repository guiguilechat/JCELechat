package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.IntAttribute;


/**
 * A hidden damage multiplier used when we don't want to show it in the UI, because another dogma attribute is taking care of the UI. Such as synchronizers when we have to use a postMul effect for to be stacking penalized against damage upgrade modules.
 */
public class RigHiddenTurretDamageMultiplier
    extends IntAttribute
{
    public static final RigHiddenTurretDamageMultiplier INSTANCE = new RigHiddenTurretDamageMultiplier();

    @Override
    public int getId() {
        return  6529;
    }

    @Override
    public boolean getHighIsGood() {
        return true;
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
        return false;
    }

    @Override
    public String toString() {
        return "RigHiddenTurretDamageMultiplier";
    }
}
