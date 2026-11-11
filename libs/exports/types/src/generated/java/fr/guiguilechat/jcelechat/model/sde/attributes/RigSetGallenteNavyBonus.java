package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.IntAttribute;


public class RigSetGallenteNavyBonus
    extends IntAttribute
{
    public static final RigSetGallenteNavyBonus INSTANCE = new RigSetGallenteNavyBonus();

    @Override
    public int getId() {
        return  6318;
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
        return "RigSetGallenteNavyBonus";
    }
}
