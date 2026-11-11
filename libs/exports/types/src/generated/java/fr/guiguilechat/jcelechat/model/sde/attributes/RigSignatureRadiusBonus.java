package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.IntAttribute;


public class RigSignatureRadiusBonus
    extends IntAttribute
{
    public static final RigSignatureRadiusBonus INSTANCE = new RigSignatureRadiusBonus();

    @Override
    public int getId() {
        return  6398;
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
        return false;
    }

    @Override
    public String toString() {
        return "RigSignatureRadiusBonus";
    }
}
