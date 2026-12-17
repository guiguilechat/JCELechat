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
import fr.guiguilechat.jcelechat.model.sde.attributes.CanFitShipGroup01;
import fr.guiguilechat.jcelechat.model.sde.attributes.CanFitShipGroup02;
import fr.guiguilechat.jcelechat.model.sde.attributes.CanFitShipGroup03;
import fr.guiguilechat.jcelechat.model.sde.attributes.CanFitShipGroup04;
import fr.guiguilechat.jcelechat.model.sde.attributes.CanFitShipGroup05;
import fr.guiguilechat.jcelechat.model.sde.attributes.CanFitShipGroup06;
import fr.guiguilechat.jcelechat.model.sde.attributes.CanFitShipGroup07;
import fr.guiguilechat.jcelechat.model.sde.attributes.CanFitShipGroup08;
import fr.guiguilechat.jcelechat.model.sde.attributes.CapacitorCapacityMultiplier;
import fr.guiguilechat.jcelechat.model.sde.attributes.CapacitorNeed;
import fr.guiguilechat.jcelechat.model.sde.attributes.Cpu;
import fr.guiguilechat.jcelechat.model.sde.attributes.CryostormSetModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.DeadspaceUnsafe;
import fr.guiguilechat.jcelechat.model.sde.attributes.Duration;
import fr.guiguilechat.jcelechat.model.sde.attributes.EquivalentStandardItem;
import fr.guiguilechat.jcelechat.model.sde.attributes.HeatAbsorbtionRateModifier;
import fr.guiguilechat.jcelechat.model.sde.attributes.HeatDamage;
import fr.guiguilechat.jcelechat.model.sde.attributes.Hp;
import fr.guiguilechat.jcelechat.model.sde.attributes.MassAddition;
import fr.guiguilechat.jcelechat.model.sde.attributes.MaxGroupActive;
import fr.guiguilechat.jcelechat.model.sde.attributes.MaxTypeFitted;
import fr.guiguilechat.jcelechat.model.sde.attributes.MetaGroupID;
import fr.guiguilechat.jcelechat.model.sde.attributes.MetaLevelOld;
import fr.guiguilechat.jcelechat.model.sde.attributes.ModuleReactivationDelay;
import fr.guiguilechat.jcelechat.model.sde.attributes.OverloadSpeedFactorBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.Power;
import fr.guiguilechat.jcelechat.model.sde.attributes.RequiredSkill1;
import fr.guiguilechat.jcelechat.model.sde.attributes.RequiredSkill1Level;
import fr.guiguilechat.jcelechat.model.sde.attributes.RequiredThermoDynamicsSkill;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetDominationAngelModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetGallenteNavyModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetMinmatarFleetModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetShadowSerpentisModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetTrueSanshaModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.SignatureRadiusBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.SpeedBoostFactor;
import fr.guiguilechat.jcelechat.model.sde.attributes.SpeedFactor;
import fr.guiguilechat.jcelechat.model.sde.attributes.TechLevel;
import fr.guiguilechat.jcelechat.model.sde.types.Module;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;

public class PropulsionModule
    extends Module
{
    @HighIsGood(false)
    @Stackable(false)
    @DefaultIntValue(0)
    public int academyitem;
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int canfitshipgroup01;
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int canfitshipgroup02;
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int canfitshipgroup03;
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int canfitshipgroup04;
    /**
     * Can be fitted to
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int canfitshipgroup05;
    /**
     * Can be fitted to
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int canfitshipgroup06;
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int canfitshipgroup07;
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int canfitshipgroup08;
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultRealValue(1.0)
    public double capacitorcapacitymultiplier;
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
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int cryostormsetmodule;
    /**
     * Modules with this attribute set to 1 can not be used in deadspace. Modules with this attribute set to 2 can not be used in deadspace even where "disableModuleBlocking" is selected
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int deadspaceunsafe;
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
    @DefaultRealValue(0.0)
    public double heatabsorbtionratemodifier;
    /**
     * 
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double heatdamage;
    /**
     * Attribute for adding mass to a ship via an afterburner or MWD.
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultIntValue(0)
    public int massaddition;
    /**
     * Maximum modules of same group that can be activated at same time, 0 = no limit, 1 = 1
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int maxgroupactive;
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
     * 3: Story-line (Cosmos)
     * 4: Faction
     * 5: Officer (rare asteroid NPCs)
     * 6: Deadspace
     * 
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int metagroupid;
    /**
     * Amount of time that has to be waited after the deactivation of this module until it can be reactivated.
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultIntValue(0)
    public int modulereactivationdelay;
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int overloadspeedfactorbonus;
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
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int requiredthermodynamicsskill;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetdominationangelmodule;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetgallentenavymodule;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetminmatarfleetmodule;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetshadowserpentismodule;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsettruesanshamodule;
    /**
     * Autogenerated skill attribute, signatureRadiusBonus
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double signatureradiusbonus;
    /**
     * Used to divide with mass to give a factor for speed boost modules
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int speedboostfactor;
    /**
     * Factor by which topspeed increases.
     */
    @HighIsGood(true)
    @Stackable(false)
    @DefaultRealValue(1.0)
    public double speedfactor;
    public static final Set<Attribute> ATTRIBUTES = Collections.unmodifiableSet(new LinkedHashSet<>(Arrays.asList(new Attribute[] {CapacitorNeed.INSTANCE, OverloadSpeedFactorBonus.INSTANCE, Duration.INSTANCE, Hp.INSTANCE, CryostormSetModule.INSTANCE, CanFitShipGroup05 .INSTANCE, CanFitShipGroup01 .INSTANCE, CapacitorCapacityMultiplier.INSTANCE, CanFitShipGroup02 .INSTANCE, SpeedFactor.INSTANCE, CanFitShipGroup03 .INSTANCE, RequiredSkill1Level.INSTANCE, CanFitShipGroup04 .INSTANCE, CanFitShipGroup06 .INSTANCE, CanFitShipGroup07 .INSTANCE, CanFitShipGroup08 .INSTANCE, MassAddition.INSTANCE, HeatAbsorbtionRateModifier.INSTANCE, MetaGroupID.INSTANCE, ModuleReactivationDelay.INSTANCE, Power.INSTANCE, DeadspaceUnsafe.INSTANCE, RigSetTrueSanshaModule.INSTANCE, TechLevel.INSTANCE, RigSetShadowSerpentisModule.INSTANCE, RigSetDominationAngelModule.INSTANCE, SignatureRadiusBonus.INSTANCE, RigSetGallenteNavyModule.INSTANCE, RigSetMinmatarFleetModule.INSTANCE, Cpu.INSTANCE, AcademyItem.INSTANCE, RequiredSkill1 .INSTANCE, EquivalentStandardItem.INSTANCE, SpeedBoostFactor.INSTANCE, MetaLevelOld.INSTANCE, MaxGroupActive.INSTANCE, HeatDamage.INSTANCE, RequiredThermoDynamicsSkill.INSTANCE, MaxTypeFitted.INSTANCE })));
    public static final PropulsionModule.MetaGroup METAGROUP = new PropulsionModule.MetaGroup();

    @Override
    public Number valueSet(Attribute attribute) {
        switch (attribute.getId()) {
            case 6325:
            {
                return academyitem;
            }
            case 1298:
            {
                return canfitshipgroup01;
            }
            case 1299:
            {
                return canfitshipgroup02;
            }
            case 1300:
            {
                return canfitshipgroup03;
            }
            case 1301:
            {
                return canfitshipgroup04;
            }
            case 1872:
            {
                return canfitshipgroup05;
            }
            case 1879:
            {
                return canfitshipgroup06;
            }
            case 1880:
            {
                return canfitshipgroup07;
            }
            case 1881:
            {
                return canfitshipgroup08;
            }
            case 147:
            {
                return capacitorcapacitymultiplier;
            }
            case 6:
            {
                return capacitorneed;
            }
            case 50:
            {
                return cpu;
            }
            case 6539:
            {
                return cryostormsetmodule;
            }
            case 801:
            {
                return deadspaceunsafe;
            }
            case 73:
            {
                return duration;
            }
            case 6326:
            {
                return equivalentstandarditem;
            }
            case 1180:
            {
                return heatabsorbtionratemodifier;
            }
            case 1211:
            {
                return heatdamage;
            }
            case 796:
            {
                return massaddition;
            }
            case 763:
            {
                return maxgroupactive;
            }
            case 2431:
            {
                return maxtypefitted;
            }
            case 1692:
            {
                return metagroupid;
            }
            case 669:
            {
                return modulereactivationdelay;
            }
            case 1223:
            {
                return overloadspeedfactorbonus;
            }
            case 30:
            {
                return power;
            }
            case 182:
            {
                return requiredskill1;
            }
            case 277:
            {
                return requiredskill1level;
            }
            case 1212:
            {
                return requiredthermodynamicsskill;
            }
            case 6376:
            {
                return rigsetdominationangelmodule;
            }
            case 6314:
            {
                return rigsetgallentenavymodule;
            }
            case 6315:
            {
                return rigsetminmatarfleetmodule;
            }
            case 6375:
            {
                return rigsetshadowserpentismodule;
            }
            case 6373:
            {
                return rigsettruesanshamodule;
            }
            case 554:
            {
                return signatureradiusbonus;
            }
            case 567:
            {
                return speedboostfactor;
            }
            case 20:
            {
                return speedfactor;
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
    public IMetaGroup<PropulsionModule> getGroup() {
        return METAGROUP;
    }

    public static class MetaGroup
        implements IMetaGroup<PropulsionModule>
    {
        public static final String RESOURCE_PATH = "SDE/types/module/PropulsionModule.yaml";
        private Map<Integer, PropulsionModule> cache = (null);

        @Override
        public IMetaCategory<? super PropulsionModule> category() {
            return Module.METACAT;
        }

        @Override
        public int getGroupId() {
            return 46;
        }

        @Override
        public String getName() {
            return "PropulsionModule";
        }

        @Override
        public synchronized Map<Integer, PropulsionModule> load() {
            if (cache == null) {
                try(final InputStreamReader reader = new InputStreamReader(PropulsionModule.MetaGroup.class.getClassLoader().getResourceAsStream((RESOURCE_PATH)))) {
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
            public LinkedHashMap<Integer, PropulsionModule> types;
        }
    }
}
