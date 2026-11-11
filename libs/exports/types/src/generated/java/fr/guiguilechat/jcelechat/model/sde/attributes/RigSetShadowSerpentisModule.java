package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.IntAttribute;


public class RigSetShadowSerpentisModule
    extends IntAttribute
{
    public static final RigSetShadowSerpentisModule INSTANCE = new RigSetShadowSerpentisModule();

    @Override
    public int getId() {
        return  6375;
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
        return "RigSetShadowSerpentisModule";
    }
}
