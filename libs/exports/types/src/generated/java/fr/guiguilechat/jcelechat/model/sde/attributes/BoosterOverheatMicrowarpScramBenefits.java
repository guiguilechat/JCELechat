package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.IntAttribute;


public class BoosterOverheatMicrowarpScramBenefits
    extends IntAttribute
{
    public static final BoosterOverheatMicrowarpScramBenefits INSTANCE = new BoosterOverheatMicrowarpScramBenefits();

    @Override
    public int getId() {
        return  6498;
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
        return "BoosterOverheatMicrowarpScramBenefits";
    }
}
