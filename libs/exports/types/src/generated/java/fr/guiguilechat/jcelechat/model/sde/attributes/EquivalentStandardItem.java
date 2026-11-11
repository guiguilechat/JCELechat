package fr.guiguilechat.jcelechat.model.sde.attributes;

import fr.guiguilechat.jcelechat.model.sde.IntAttribute;


/**
 * Used by AIR Academy types to indicate which T1 item they are equivalent to
 */
public class EquivalentStandardItem
    extends IntAttribute
{
    public static final EquivalentStandardItem INSTANCE = new EquivalentStandardItem();

    @Override
    public int getId() {
        return  6326;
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
        return "EquivalentStandardItem";
    }
}
