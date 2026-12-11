package fr.guiguilechat.jcelechat.libs.httpsde.compiled.fighterAbilitiesByType;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EfighterAbilitiesByType
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/fighterAbilitiesByType.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EfighterAbilitiesByType.FighterAbilitiesByTypeAbilitySlot0 abilitySlot0;
    public EfighterAbilitiesByType.FighterAbilitiesByTypeAbilitySlot1 abilitySlot1;
    public EfighterAbilitiesByType.FighterAbilitiesByTypeAbilitySlot2 abilitySlot2;

    public class FighterAbilitiesByTypeAbilitySlot0 {
        public int abilityID;
    }

    public class FighterAbilitiesByTypeAbilitySlot1 {
        public int abilityID;
        public int cooldownSeconds;
    }

    public class FighterAbilitiesByTypeAbilitySlot2 {
        public int abilityID;
        public EfighterAbilitiesByType.FighterAbilitiesByTypeAbilitySlot2Charges charges;
    }

    public class FighterAbilitiesByTypeAbilitySlot2Charges {
        public int chargeCount;
        public int rearmTimeSeconds;
    }
}
