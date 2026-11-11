package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.RealAttribute;


public class ISAFighterExplosionRadiusReductionBonusActive
    extends RealAttribute
{
    public static final ISAFighterExplosionRadiusReductionBonusActive INSTANCE = new ISAFighterExplosionRadiusReductionBonusActive();

    @Override
    public int getId() {
        return  6477;
    }

    @Override
    public boolean getHighIsGood() {
        return false;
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
        return "ISAFighterExplosionRadiusReductionBonusActive";
    }
}
