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
import fr.guiguilechat.jcelechat.model.sde.attributes.ArmorHPBonusAdd;
import fr.guiguilechat.jcelechat.model.sde.attributes.Cpu;
import fr.guiguilechat.jcelechat.model.sde.attributes.Hp;
import fr.guiguilechat.jcelechat.model.sde.attributes.MassAddition;
import fr.guiguilechat.jcelechat.model.sde.attributes.MetaGroupID;
import fr.guiguilechat.jcelechat.model.sde.attributes.MetaLevelOld;
import fr.guiguilechat.jcelechat.model.sde.attributes.Power;
import fr.guiguilechat.jcelechat.model.sde.attributes.RequiredSkill1;
import fr.guiguilechat.jcelechat.model.sde.attributes.RequiredSkill1Level;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetAmarrNavyModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetDarkBloodModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetGallenteNavyModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetShadowSerpentisModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.TechLevel;
import fr.guiguilechat.jcelechat.model.sde.types.Module;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;

public class ArmorPlate
    extends Module
{
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int armorhpbonusadd;
    /**
     * CPU need of module
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double cpu;
    /**
     * Attribute for adding mass to a ship via an afterburner or MWD.
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultIntValue(0)
    public int massaddition;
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
    public int rigsetamarrnavymodule;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetdarkbloodmodule;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetgallentenavymodule;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetshadowserpentismodule;
    public static final Set<Attribute> ATTRIBUTES = Collections.unmodifiableSet(new LinkedHashSet<>(Arrays.asList(new Attribute[] {RigSetDarkBloodModule.INSTANCE, TechLevel.INSTANCE, ArmorHPBonusAdd.INSTANCE, RigSetShadowSerpentisModule.INSTANCE, RigSetAmarrNavyModule.INSTANCE, Hp.INSTANCE, RigSetGallenteNavyModule.INSTANCE, Cpu.INSTANCE, RequiredSkill1Level.INSTANCE, RequiredSkill1 .INSTANCE, MetaLevelOld.INSTANCE, MassAddition.INSTANCE, MetaGroupID.INSTANCE, Power.INSTANCE })));
    public static final ArmorPlate.MetaGroup METAGROUP = new ArmorPlate.MetaGroup();

    @Override
    public Number valueSet(Attribute attribute) {
        switch (attribute.getId()) {
            case  1159 :
            {
                return armorhpbonusadd;
            }
            case  50 :
            {
                return cpu;
            }
            case  796 :
            {
                return massaddition;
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
            case  6312 :
            {
                return rigsetamarrnavymodule;
            }
            case  6372 :
            {
                return rigsetdarkbloodmodule;
            }
            case  6314 :
            {
                return rigsetgallentenavymodule;
            }
            case  6375 :
            {
                return rigsetshadowserpentismodule;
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
    public IMetaGroup<ArmorPlate> getGroup() {
        return METAGROUP;
    }

    public static class MetaGroup
        implements IMetaGroup<ArmorPlate>
    {
        public static final String RESOURCE_PATH = "SDE/types/module/ArmorPlate.yaml";
        private Map<Integer, ArmorPlate> cache = (null);

        @Override
        public IMetaCategory<? super ArmorPlate> category() {
            return Module.METACAT;
        }

        @Override
        public int getGroupId() {
            return  329;
        }

        @Override
        public String getName() {
            return "ArmorPlate";
        }

        @Override
        public synchronized Map<Integer, ArmorPlate> load() {
            if (cache == null) {
                try(final InputStreamReader reader = new InputStreamReader(ArmorPlate.MetaGroup.class.getClassLoader().getResourceAsStream((RESOURCE_PATH)))) {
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
            public LinkedHashMap<Integer, ArmorPlate> types;
        }
    }
}
