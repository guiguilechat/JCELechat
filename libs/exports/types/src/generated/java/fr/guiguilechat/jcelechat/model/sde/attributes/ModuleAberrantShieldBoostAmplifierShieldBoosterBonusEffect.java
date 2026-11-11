package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.RealAttribute;


public class ModuleAberrantShieldBoostAmplifierShieldBoosterBonusEffect
    extends RealAttribute
{
    public static final ModuleAberrantShieldBoostAmplifierShieldBoosterBonusEffect INSTANCE = new ModuleAberrantShieldBoostAmplifierShieldBoosterBonusEffect();

    @Override
    public int getId() {
        return  6482;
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
        return "ModuleAberrantShieldBoostAmplifierShieldBoosterBonusEffect";
    }
}
