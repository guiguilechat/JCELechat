package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.RealAttribute;


public class ISAFighterExplosionVelocityBonusActive
    extends RealAttribute
{
    public static final ISAFighterExplosionVelocityBonusActive INSTANCE = new ISAFighterExplosionVelocityBonusActive();

    @Override
    public int getId() {
        return  6478;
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
        return true;
    }

    @Override
    public String toString() {
        return "ISAFighterExplosionVelocityBonusActive";
    }
}
