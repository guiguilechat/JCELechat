package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.IntAttribute;


public class RoleMaxActiveDronesAssign
    extends IntAttribute
{
    public static final RoleMaxActiveDronesAssign INSTANCE = new RoleMaxActiveDronesAssign();

    @Override
    public int getId() {
        return  6535;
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
        return false;
    }

    @Override
    public boolean getStackable() {
        return false;
    }

    @Override
    public String toString() {
        return "RoleMaxActiveDronesAssign";
    }
}
