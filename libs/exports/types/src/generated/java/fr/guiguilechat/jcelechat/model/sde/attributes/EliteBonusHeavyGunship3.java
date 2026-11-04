package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.IntAttribute;


/**
 * 
 */
public class EliteBonusHeavyGunship3
    extends IntAttribute
{
    public static final EliteBonusHeavyGunship3 INSTANCE = new EliteBonusHeavyGunship3();

    @Override
    public int getId() {
        return  6476;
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
        return true;
    }

    @Override
    public String toString() {
        return "EliteBonusHeavyGunship3";
    }
}
