package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.IntAttribute;


public class RigSetDominationAngelBonus
    extends IntAttribute
{
    public static final RigSetDominationAngelBonus INSTANCE = new RigSetDominationAngelBonus();

    @Override
    public int getId() {
        return  6381;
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
        return "RigSetDominationAngelBonus";
    }
}
