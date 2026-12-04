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
import fr.guiguilechat.jcelechat.model.sde.attributes.AcademyItem;
import fr.guiguilechat.jcelechat.model.sde.attributes.CapacitorNeed;
import fr.guiguilechat.jcelechat.model.sde.attributes.CapacitorRechargeRateMultiplier;
import fr.guiguilechat.jcelechat.model.sde.attributes.Cpu;
import fr.guiguilechat.jcelechat.model.sde.attributes.DisallowRepeatingActivation;
import fr.guiguilechat.jcelechat.model.sde.attributes.Duration;
import fr.guiguilechat.jcelechat.model.sde.attributes.EquivalentStandardItem;
import fr.guiguilechat.jcelechat.model.sde.attributes.Hp;
import fr.guiguilechat.jcelechat.model.sde.attributes.MaxTypeFitted;
import fr.guiguilechat.jcelechat.model.sde.attributes.MetaGroupID;
import fr.guiguilechat.jcelechat.model.sde.attributes.MetaLevelOld;
import fr.guiguilechat.jcelechat.model.sde.attributes.ModuleAberrantCapRechargerBonusEffectFAKE;
import fr.guiguilechat.jcelechat.model.sde.attributes.ModuleAberrantCapacitorRechargeRatePostAssignmentHidden;
import fr.guiguilechat.jcelechat.model.sde.attributes.ModuleReactivationDelay;
import fr.guiguilechat.jcelechat.model.sde.attributes.Power;
import fr.guiguilechat.jcelechat.model.sde.attributes.RequiredSkill1;
import fr.guiguilechat.jcelechat.model.sde.attributes.RequiredSkill1Level;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetAmarrNavyModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetDarkBloodModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetTrueSanshaModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.TechLevel;
import fr.guiguilechat.jcelechat.model.sde.types.Module;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;

public class CapacitorRecharger
    extends Module
{
    /**
     * Amount of time taken to fully recharge the capacitor.
     * This is a HIDDEN postAssignment Attribute - We need to do some bad things to get a 0.88x multiplier to be a 0.64x multiplier. This seemed to be the cleanest way without dividing the number by 1.375 or making a new dogma attribute with postPercentage that wouldn't be as strong. This is probably the easiest way to not confuse future game designers and balancers
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultRealValue(1.0)
    public double moduleaberrantcapacitorrechargeratepostassignmenthidden;
    @HighIsGood(false)
    @Stackable(false)
    @DefaultIntValue(0)
    public int academyitem;
    /**
     * The amount of charge used from the capacitor for a module activation.
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double capacitorneed;
    /**
     * Multiplier to the capacitors recharge rate.
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultRealValue(1.0)
    public double capacitorrechargeratemultiplier;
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
     * Used by AIR Academy types to indicate which T1 item they are equivalent to
     */
    @HighIsGood(false)
    @Stackable(false)
    @DefaultIntValue(0)
    public int equivalentstandarditem;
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
    @Stackable(true)
    @DefaultIntValue(1)
    public int moduleaberrantcaprechargerbonuseffectfake;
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
    public int rigsetamarrnavymodule;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetdarkbloodmodule;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsettruesanshamodule;
    public static final Set<Attribute> ATTRIBUTES = Collections.unmodifiableSet(new LinkedHashSet<>(Arrays.asList(new Attribute[] {RigSetDarkBloodModule.INSTANCE, RigSetTrueSanshaModule.INSTANCE, CapacitorNeed.INSTANCE, TechLevel.INSTANCE, RigSetAmarrNavyModule.INSTANCE, Duration.INSTANCE, Hp.INSTANCE, CapacitorRechargeRateMultiplier.INSTANCE, Cpu.INSTANCE, ModuleAberrantCapRechargerBonusEffectFAKE.INSTANCE, RequiredSkill1Level.INSTANCE, AcademyItem.INSTANCE, RequiredSkill1 .INSTANCE, EquivalentStandardItem.INSTANCE, DisallowRepeatingActivation.INSTANCE, MetaLevelOld.INSTANCE, MetaGroupID.INSTANCE, ModuleReactivationDelay.INSTANCE, ModuleAberrantCapacitorRechargeRatePostAssignmentHidden.INSTANCE, Power.INSTANCE, MaxTypeFitted.INSTANCE })));
    public static final CapacitorRecharger.MetaGroup METAGROUP = new CapacitorRecharger.MetaGroup();

    @Override
    public Number valueSet(Attribute attribute) {
        switch (attribute.getId()) {
            case  6557 :
            {
                return moduleaberrantcapacitorrechargeratepostassignmenthidden;
            }
            case  6325 :
            {
                return academyitem;
            }
            case  6 :
            {
                return capacitorneed;
            }
            case  144 :
            {
                return capacitorrechargeratemultiplier;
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
            case  6326 :
            {
                return equivalentstandarditem;
            }
            case  2431 :
            {
                return maxtypefitted;
            }
            case  1692 :
            {
                return metagroupid;
            }
            case  6484 :
            {
                return moduleaberrantcaprechargerbonuseffectfake;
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
            case  6312 :
            {
                return rigsetamarrnavymodule;
            }
            case  6372 :
            {
                return rigsetdarkbloodmodule;
            }
            case  6373 :
            {
                return rigsettruesanshamodule;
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
    public IMetaGroup<CapacitorRecharger> getGroup() {
        return METAGROUP;
    }

    public static class MetaGroup
        implements IMetaGroup<CapacitorRecharger>
    {
        public static final String RESOURCE_PATH = "SDE/types/module/CapacitorRecharger.yaml";
        private Map<Integer, CapacitorRecharger> cache = (null);

        @Override
        public IMetaCategory<? super CapacitorRecharger> category() {
            return Module.METACAT;
        }

        @Override
        public int getGroupId() {
            return  43;
        }

        @Override
        public String getName() {
            return "CapacitorRecharger";
        }

        @Override
        public synchronized Map<Integer, CapacitorRecharger> load() {
            if (cache == null) {
                try(final InputStreamReader reader = new InputStreamReader(CapacitorRecharger.MetaGroup.class.getClassLoader().getResourceAsStream((RESOURCE_PATH)))) {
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
            public LinkedHashMap<Integer, CapacitorRecharger> types;
        }
    }
}
