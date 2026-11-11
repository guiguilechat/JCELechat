package fr.guiguilechat.jcelechat.model.sde.types.module;

import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import fr.guiguilechat.jcelechat.model.sde.Attribute;
import fr.guiguilechat.jcelechat.model.sde.IMetaCategory;
import fr.guiguilechat.jcelechat.model.sde.IMetaGroup;
import fr.guiguilechat.jcelechat.model.sde.annotations.DefaultIntValue;
import fr.guiguilechat.jcelechat.model.sde.annotations.DefaultRealValue;
import fr.guiguilechat.jcelechat.model.sde.annotations.HighIsGood;
import fr.guiguilechat.jcelechat.model.sde.annotations.Stackable;
import fr.guiguilechat.jcelechat.model.sde.attributes.CapacitorNeed;
import fr.guiguilechat.jcelechat.model.sde.attributes.Cpu;
import fr.guiguilechat.jcelechat.model.sde.attributes.DisallowRepeatingActivation;
import fr.guiguilechat.jcelechat.model.sde.attributes.Duration;
import fr.guiguilechat.jcelechat.model.sde.attributes.HeatDamageBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.Hp;
import fr.guiguilechat.jcelechat.model.sde.attributes.MaxTypeFitted;
import fr.guiguilechat.jcelechat.model.sde.attributes.MetaGroupID;
import fr.guiguilechat.jcelechat.model.sde.attributes.MetaLevelOld;
import fr.guiguilechat.jcelechat.model.sde.attributes.ModuleAberrantShieldBoostAmplifierShieldBoosterBonusEffect;
import fr.guiguilechat.jcelechat.model.sde.attributes.ModuleReactivationDelay;
import fr.guiguilechat.jcelechat.model.sde.attributes.Power;
import fr.guiguilechat.jcelechat.model.sde.attributes.RequiredSkill1;
import fr.guiguilechat.jcelechat.model.sde.attributes.RequiredSkill1Level;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetCaldariNavyModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetDominationAngelModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetDreadGuristasModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetMinmatarFleetModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.ShieldBoostMultiplier;
import fr.guiguilechat.jcelechat.model.sde.attributes.TechLevel;
import fr.guiguilechat.jcelechat.model.sde.types.Module;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;

public class ShieldBoostAmplifier
    extends Module
{
    /**
     * The amount of charge used from the capacitor for a module activation.
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double capacitorneed;
    /**
     * CPU need of module
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double cpu;
    /**
     * If set, this module cannot be activated and made to autorepeat.
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int disallowrepeatingactivation;
    /**
     * Length of activation time.
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double duration;
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int heatdamagebonus;
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int maxtypefitted;
    /**
     * Authoring has been moved to FSD.
     * meta group of type
     * 
     *  3: Story-line (Cosmos)
     *  4: Faction
     *  5: Officer (rare asteroid NPCs)
     *  6: Deadspace
     * 
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int metagroupid;
    @HighIsGood(true)
    @Stackable(false)
    @DefaultRealValue(0.0)
    public double moduleaberrantshieldboostamplifiershieldboosterbonuseffect;
    /**
     * Amount of time that has to be waited after the deactivation of this module until it can be reactivated.
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultIntValue(0)
    public int modulereactivationdelay;
    /**
     * current power need
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultIntValue(0)
    public int power;
    /**
     * The type ID of the skill that is required.
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int requiredskill1;
    /**
     * Required skill level for skill 1
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int requiredskill1level;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetcaldarinavymodule;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetdominationangelmodule;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetdreadguristasmodule;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetminmatarfleetmodule;
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double shieldboostmultiplier;
    public static final Set<Attribute> ATTRIBUTES = Collections.unmodifiableSet(new LinkedHashSet<>(Arrays.asList(new Attribute[] {ShieldBoostMultiplier.INSTANCE, RigSetDreadGuristasModule.INSTANCE, CapacitorNeed.INSTANCE, TechLevel.INSTANCE, RigSetDominationAngelModule.INSTANCE, RigSetCaldariNavyModule.INSTANCE, Duration.INSTANCE, Hp.INSTANCE, RigSetMinmatarFleetModule.INSTANCE, Cpu.INSTANCE, ModuleAberrantShieldBoostAmplifierShieldBoosterBonusEffect.INSTANCE, RequiredSkill1Level.INSTANCE, RequiredSkill1 .INSTANCE, DisallowRepeatingActivation.INSTANCE, MetaLevelOld.INSTANCE, MetaGroupID.INSTANCE, HeatDamageBonus.INSTANCE, ModuleReactivationDelay.INSTANCE, Power.INSTANCE, MaxTypeFitted.INSTANCE })));
    public static final ShieldBoostAmplifier.MetaGroup METAGROUP = new ShieldBoostAmplifier.MetaGroup();

    @Override
    public Number valueSet(Attribute attribute) {
        switch (attribute.getId()) {
            case  6 :
            {
                return capacitorneed;
            }
            case  50 :
            {
                return cpu;
            }
            case  1014 :
            {
                return disallowrepeatingactivation;
            }
            case  73 :
            {
                return duration;
            }
            case  1213 :
            {
                return heatdamagebonus;
            }
            case  2431 :
            {
                return maxtypefitted;
            }
            case  1692 :
            {
                return metagroupid;
            }
            case  6482 :
            {
                return moduleaberrantshieldboostamplifiershieldboosterbonuseffect;
            }
            case  669 :
            {
                return modulereactivationdelay;
            }
            case  30 :
            {
                return power;
            }
            case  182 :
            {
                return requiredskill1;
            }
            case  277 :
            {
                return requiredskill1level;
            }
            case  6313 :
            {
                return rigsetcaldarinavymodule;
            }
            case  6376 :
            {
                return rigsetdominationangelmodule;
            }
            case  6374 :
            {
                return rigsetdreadguristasmodule;
            }
            case  6315 :
            {
                return rigsetminmatarfleetmodule;
            }
            case  548 :
            {
                return shieldboostmultiplier;
            }
            default:
            {
                return super.valueSet((attribute));
            }
        }
    }

    @Override
    public Set<Attribute> getAttributes() {
        return ATTRIBUTES;
    }

    @Override
    public IMetaGroup<ShieldBoostAmplifier> getGroup() {
        return METAGROUP;
    }

    public static class MetaGroup
        implements IMetaGroup<ShieldBoostAmplifier>
    {
        public static final String RESOURCE_PATH = "SDE/types/module/ShieldBoostAmplifier.yaml";
        private Map<Integer, ShieldBoostAmplifier> cache = (null);

        @Override
        public IMetaCategory<? super ShieldBoostAmplifier> category() {
            return Module.METACAT;
        }

        @Override
        public int getGroupId() {
            return  338;
        }

        @Override
        public String getName() {
            return "ShieldBoostAmplifier";
        }

        @Override
        public synchronized Map<Integer, ShieldBoostAmplifier> load() {
            if (cache == null) {
                try(final InputStreamReader reader = new InputStreamReader(ShieldBoostAmplifier.MetaGroup.class.getClassLoader().getResourceAsStream((RESOURCE_PATH)))) {
                    LoaderOptions options = new LoaderOptions();
                    options.setCodePointLimit(Integer.MAX_VALUE);
                    cache = new Yaml(options).loadAs(reader, (Container.class)).types;
                } catch (final Exception exception) {
                    throw new UnsupportedOperationException("catch this", exception);
                }
            }
            return Collections.unmodifiableMap(cache);
        }

        private static class Container {
            public LinkedHashMap<Integer, ShieldBoostAmplifier> types;
        }
    }
}
