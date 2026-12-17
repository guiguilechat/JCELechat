package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.IntAttribute;


/**
 * Cap for rigSetCryostormBonus: the number of Cryostorm modules a Cryostorm Synchronizer counts.
 */
public class RigSetCryostormMaxModules
    extends IntAttribute
{
    public static final RigSetCryostormMaxModules INSTANCE = new RigSetCryostormMaxModules();

    @Override
    public int getId() {
        return 6541;
    }

    @Override
    public boolean getHighIsGood() {
        return true;
    }

    @Override
    public Number getDefaultValue() {
        return 4.0;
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
        return "RigSetCryostormMaxModules";
    }
}
