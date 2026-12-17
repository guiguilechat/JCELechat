package fr.guiguilechat.jcelechat.libs.httpsde.compiled.fighterAbilitiesByType;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.fighterAbilities.EfighterAbilities;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EfighterAbilitiesByType
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/fighterAbilitiesByType.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public EfighterAbilitiesByType.FighterAbilitiesByTypeAbilitySlot0 abilitySlot0;
    public EfighterAbilitiesByType.FighterAbilitiesByTypeAbilitySlot1 abilitySlot1;
    public EfighterAbilitiesByType.FighterAbilitiesByTypeAbilitySlot2 abilitySlot2;

    @Override
    public int hashCode() {
        return (int) typeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EfighterAbilitiesByType) obj).typeID == typeID;
    }

    public class FighterAbilitiesByTypeAbilitySlot0 {
        public int abilityID;

        private volatile EfighterAbilities ability;

        public EfighterAbilities ability() {
            EfighterAbilities ret = this.ability;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.ability;
                    if (ret == null) {
                        ret = catalog().fighterAbilities().byId(abilityID);
                        this.ability = ret;
                    }
                }
            }
            return ret;
        }
    }

    public class FighterAbilitiesByTypeAbilitySlot1 {
        public int abilityID;
        public int cooldownSeconds;

        private volatile EfighterAbilities ability;

        public EfighterAbilities ability() {
            EfighterAbilities ret = this.ability;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.ability;
                    if (ret == null) {
                        ret = catalog().fighterAbilities().byId(abilityID);
                        this.ability = ret;
                    }
                }
            }
            return ret;
        }
    }

    public class FighterAbilitiesByTypeAbilitySlot2 {
        public int abilityID;
        public EfighterAbilitiesByType.FighterAbilitiesByTypeAbilitySlot2Charges charges;

        private volatile EfighterAbilities ability;

        public EfighterAbilities ability() {
            EfighterAbilities ret = this.ability;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.ability;
                    if (ret == null) {
                        ret = catalog().fighterAbilities().byId(abilityID);
                        this.ability = ret;
                    }
                }
            }
            return ret;
        }
    }

    public class FighterAbilitiesByTypeAbilitySlot2Charges {
        public int chargeCount;
        public int rearmTimeSeconds;
    }

    private volatile Etypes type;

    public Etypes type() {
        Etypes ret = this.type;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.type;
                if (ret == null) {
                    ret = catalog().types().byId(typeID);
                    this.type = ret;
                }
            }
        }
        return ret;
    }
}
