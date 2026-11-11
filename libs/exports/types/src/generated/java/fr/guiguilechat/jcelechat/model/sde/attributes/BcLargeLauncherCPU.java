package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.RealAttribute;


/**
 * Used by Battlecruisers for large missile launcher CPU reduction
 */
public class BcLargeLauncherCPU
    extends RealAttribute
{
    public static final BcLargeLauncherCPU INSTANCE = new BcLargeLauncherCPU();

    @Override
    public int getId() {
        return  6281;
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
        return "BcLargeLauncherCPU";
    }
}
