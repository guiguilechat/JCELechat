package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.IntAttribute;


public class RigMissileLauncherDamageBonus
    extends IntAttribute
{
    public static final RigMissileLauncherDamageBonus INSTANCE = new RigMissileLauncherDamageBonus();

    @Override
    public int getId() {
        return  6407;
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
        return true;
    }

    @Override
    public boolean getStackable() {
        return false;
    }

    @Override
    public String toString() {
        return "RigMissileLauncherDamageBonus";
    }
}
