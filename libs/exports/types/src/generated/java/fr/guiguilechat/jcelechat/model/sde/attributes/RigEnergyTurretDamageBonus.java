package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.IntAttribute;


public class RigEnergyTurretDamageBonus
    extends IntAttribute
{
    public static final RigEnergyTurretDamageBonus INSTANCE = new RigEnergyTurretDamageBonus();

    @Override
    public int getId() {
        return  6405;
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
        return "RigEnergyTurretDamageBonus";
    }
}
