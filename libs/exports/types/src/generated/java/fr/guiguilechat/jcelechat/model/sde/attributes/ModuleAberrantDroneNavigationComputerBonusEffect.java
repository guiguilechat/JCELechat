package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.IntAttribute;


public class ModuleAberrantDroneNavigationComputerBonusEffect
    extends IntAttribute
{
    public static final ModuleAberrantDroneNavigationComputerBonusEffect INSTANCE = new ModuleAberrantDroneNavigationComputerBonusEffect();

    @Override
    public int getId() {
        return  6483;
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
        return "ModuleAberrantDroneNavigationComputerBonusEffect";
    }
}
