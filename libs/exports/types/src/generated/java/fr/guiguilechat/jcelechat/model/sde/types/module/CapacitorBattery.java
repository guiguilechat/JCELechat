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
import fr.guiguilechat.jcelechat.model.sde.attributes.CapacitorBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.Cpu;
import fr.guiguilechat.jcelechat.model.sde.attributes.EnergyWarfareResistanceBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.EquivalentStandardItem;
import fr.guiguilechat.jcelechat.model.sde.attributes.Hp;
import fr.guiguilechat.jcelechat.model.sde.attributes.MetaGroupID;
import fr.guiguilechat.jcelechat.model.sde.attributes.MetaLevelOld;
import fr.guiguilechat.jcelechat.model.sde.attributes.Power;
import fr.guiguilechat.jcelechat.model.sde.attributes.RequiredSkill1;
import fr.guiguilechat.jcelechat.model.sde.attributes.RequiredSkill1Level;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetDarkBloodModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetDominationAngelModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetMinmatarFleetModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.TechLevel;
import fr.guiguilechat.jcelechat.model.sde.types.Module;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;

public class CapacitorBattery
    extends Module
{
    @HighIsGood(false)
    @Stackable(false)
    @DefaultIntValue(0)
    public int academyitem;
    /**
     * Extra batteries to add capacitor.
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int capacitorbonus;
    /**
     * CPU need of module
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double cpu;
    /**
     * 
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultIntValue(0)
    public int energywarfareresistancebonus;
    /**
     * Used by AIR Academy types to indicate which T1 item they are equivalent to
     */
    @HighIsGood(false)
    @Stackable(false)
    @DefaultIntValue(0)
    public int equivalentstandarditem;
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
    public int rigsetdarkbloodmodule;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetdominationangelmodule;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetminmatarfleetmodule;
    public static final Set<Attribute> ATTRIBUTES = Collections.unmodifiableSet(new LinkedHashSet<>(Arrays.asList(new Attribute[] {CapacitorBonus.INSTANCE, RigSetDarkBloodModule.INSTANCE, TechLevel.INSTANCE, RigSetDominationAngelModule.INSTANCE, Hp.INSTANCE, RigSetMinmatarFleetModule.INSTANCE, Cpu.INSTANCE, RequiredSkill1Level.INSTANCE, AcademyItem.INSTANCE, RequiredSkill1 .INSTANCE, EquivalentStandardItem.INSTANCE, MetaLevelOld.INSTANCE, EnergyWarfareResistanceBonus.INSTANCE, MetaGroupID.INSTANCE, Power.INSTANCE })));
    public static final CapacitorBattery.MetaGroup METAGROUP = new CapacitorBattery.MetaGroup();

    @Override
    public Number valueSet(Attribute attribute) {
        switch (attribute.getId()) {
            case  6325 :
            {
                return academyitem;
            }
            case  67 :
            {
                return capacitorbonus;
            }
            case  50 :
            {
                return cpu;
            }
            case  2267 :
            {
                return energywarfareresistancebonus;
            }
            case  6326 :
            {
                return equivalentstandarditem;
            }
            case  1692 :
            {
                return metagroupid;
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
            case  6372 :
            {
                return rigsetdarkbloodmodule;
            }
            case  6376 :
            {
                return rigsetdominationangelmodule;
            }
            case  6315 :
            {
                return rigsetminmatarfleetmodule;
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
    public IMetaGroup<CapacitorBattery> getGroup() {
        return METAGROUP;
    }

    public static class MetaGroup
        implements IMetaGroup<CapacitorBattery>
    {
        public static final String RESOURCE_PATH = "SDE/types/module/CapacitorBattery.yaml";
        private Map<Integer, CapacitorBattery> cache = (null);

        @Override
        public IMetaCategory<? super CapacitorBattery> category() {
            return Module.METACAT;
        }

        @Override
        public int getGroupId() {
            return  61;
        }

        @Override
        public String getName() {
            return "CapacitorBattery";
        }

        @Override
        public synchronized Map<Integer, CapacitorBattery> load() {
            if (cache == null) {
                try(final InputStreamReader reader = new InputStreamReader(CapacitorBattery.MetaGroup.class.getClassLoader().getResourceAsStream((RESOURCE_PATH)))) {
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
            public LinkedHashMap<Integer, CapacitorBattery> types;
        }
    }
}
