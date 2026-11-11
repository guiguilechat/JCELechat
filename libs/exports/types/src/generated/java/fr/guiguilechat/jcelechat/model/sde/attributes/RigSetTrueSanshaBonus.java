package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.IntAttribute;


public class RigSetTrueSanshaBonus
    extends IntAttribute
{
    public static final RigSetTrueSanshaBonus INSTANCE = new RigSetTrueSanshaBonus();

    @Override
    public int getId() {
        return  6378;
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
        return "RigSetTrueSanshaBonus";
    }
}
