package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.RealAttribute;


/**
 * Used by Battlecruisers for large missile launcher powergrid reduction
 */
public class BcLargeLauncherPower
    extends RealAttribute
{
    public static final BcLargeLauncherPower INSTANCE = new BcLargeLauncherPower();

    @Override
    public int getId() {
        return  6280;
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
        return true;
    }

    @Override
    public String toString() {
        return "BcLargeLauncherPower";
    }
}
