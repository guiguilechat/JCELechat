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
import fr.guiguilechat.jcelechat.model.sde.attributes.ArmorHpBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.CapNeedBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.CapacitorCapacityBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.Drawback;
import fr.guiguilechat.jcelechat.model.sde.attributes.DroneDamageBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.DurationSkillBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.EmDamageResistanceBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.ExplosiveDamageResistanceBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.FalloffBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.Hp;
import fr.guiguilechat.jcelechat.model.sde.attributes.HullHpBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.KineticDamageResistanceBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.MaxGroupFitted;
import fr.guiguilechat.jcelechat.model.sde.attributes.MaxTargetRangeBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.MetaLevelOld;
import fr.guiguilechat.jcelechat.model.sde.attributes.RangeSkillBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RepairBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigAfterburnerCapacitorCostPenalty;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigAfterburnerOverloadingBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigAfterburnerSpeedBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigCapRechargeTimePenalty;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigCryostormHeatDamageBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigCryostormOverloadBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigCryostormOverloadBonusPerModule;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigDroneControlRangePenalty;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigEnergyTurretDamageBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigHiddenMissileDamageMultiplier;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigHiddenTurretDamageMultiplier;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigHybridTurretDamageBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigMissileLauncherDamageBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigNosferatuNeutralizerDrainAmount;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigNosferatuNeutralizerDrainAmountOverheatingBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigNosferatuNeutralizerFalloffRange;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigNosferatuNeutralizerOptimalRange;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigProjectileTurretDamageBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetAmarrNavyBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetCaldariNavyBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetCryostormBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetCryostormMaxModules;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetDarkBloodBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetDominationAngelBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetDreadGuristasBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetGallenteNavyBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetMinmatarFleetBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetShadowSerpentisBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSetTrueSanshaBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigShieldArmorHullHitpointsPenalty;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSignatureRadiusBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigSize;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigStasisWebResistance;
import fr.guiguilechat.jcelechat.model.sde.attributes.RigTargetingRangePenalty;
import fr.guiguilechat.jcelechat.model.sde.attributes.ScanSkillEwStrengthBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.ShieldCapacityBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.SpeedFactor;
import fr.guiguilechat.jcelechat.model.sde.attributes.TechLevel;
import fr.guiguilechat.jcelechat.model.sde.attributes.ThermalDamageResistanceBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.TrackingSpeedBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.UpgradeCost;
import fr.guiguilechat.jcelechat.model.sde.attributes.VelocityBonus;
import fr.guiguilechat.jcelechat.model.sde.attributes.WarpSBonus;
import fr.guiguilechat.jcelechat.model.sde.types.Module;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;

public class RigSynchronizer
    extends Module
{
    /**
     * Autogenerated skill attribute, WarpSBonus
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int warpsbonus;
    /**
     * Autogenerated skill attribute, armorHpBonus
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int armorhpbonus;
    /**
     * Autogenerated skill attribute, capNeedBonus
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultIntValue(0)
    public int capneedbonus;
    /**
     * Autogenerated skill attribute, CapacitorCapacityBonus
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double capacitorcapacitybonus;
    /**
     * used on rigs
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(10)
    public int drawback;
    /**
     * droneDamageBonus
     */
    @HighIsGood(true)
    @Stackable(false)
    @DefaultRealValue(0.0)
    public double dronedamagebonus;
    /**
     * Autogenerated skill attribute, DurationBonus
     */
    @HighIsGood(false)
    @Stackable(true)
    @DefaultIntValue(0)
    public int durationskillbonus;
    /**
     * 
     */
    @HighIsGood(false)
    @Stackable(false)
    @DefaultRealValue(0.0)
    public double emdamageresistancebonus;
    /**
     * 
     */
    @HighIsGood(false)
    @Stackable(false)
    @DefaultRealValue(0.0)
    public double explosivedamageresistancebonus;
    /**
     * Autogenerated skill attribute, falloffBonus
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double falloffbonus;
    /**
     * Autogenerated skill attribute, hullHpBonus
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double hullhpbonus;
    /**
     * 
     */
    @HighIsGood(false)
    @Stackable(false)
    @DefaultRealValue(0.0)
    public double kineticdamageresistancebonus;
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int maxgroupfitted;
    /**
     * Bonus to Max Targeting Range
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double maxtargetrangebonus;
    /**
     * Autogenerated skill attribute, rangeSkillBonus
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rangeskillbonus;
    /**
     * Autogenerated skill attribute, repairBonus
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int repairbonus;
    @HighIsGood(false)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigafterburnercapacitorcostpenalty;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigafterburneroverloadingbonus;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigafterburnerspeedbonus;
    @HighIsGood(false)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigcaprechargetimepenalty;
    @HighIsGood(false)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigcryostormheatdamagebonus;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double rigcryostormoverloadbonus;
    /**
     * Overload bonus per counted Cryostorm module. Multiplied by rigSetCryostormBonus, then added to rigCryostormOverloadBonus.
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double rigcryostormoverloadbonuspermodule;
    @HighIsGood(false)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigdronecontrolrangepenalty;
    @HighIsGood(true)
    @Stackable(false)
    @DefaultIntValue(0)
    public int rigenergyturretdamagebonus;
    /**
     * A hidden damage multiplier used when we don't want to show it in the UI, because another dogma attribute is taking care of the UI. Such as caldari synchronizers when we have to use a preMul effect for to be stacking penalized against damage upgrade modules.
     */
    @HighIsGood(true)
    @Stackable(false)
    @DefaultIntValue(1)
    public int righiddenmissiledamagemultiplier;
    /**
     * A hidden damage multiplier used when we don't want to show it in the UI, because another dogma attribute is taking care of the UI. Such as synchronizers when we have to use a postMul effect for to be stacking penalized against damage upgrade modules.
     */
    @HighIsGood(true)
    @Stackable(false)
    @DefaultIntValue(1)
    public int righiddenturretdamagemultiplier;
    @HighIsGood(true)
    @Stackable(false)
    @DefaultIntValue(0)
    public int righybridturretdamagebonus;
    @HighIsGood(true)
    @Stackable(false)
    @DefaultIntValue(0)
    public int rigmissilelauncherdamagebonus;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rignosferatuneutralizerdrainamount;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rignosferatuneutralizerdrainamountoverheatingbonus;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rignosferatuneutralizerfalloffrange;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rignosferatuneutralizeroptimalrange;
    @HighIsGood(true)
    @Stackable(false)
    @DefaultIntValue(0)
    public int rigprojectileturretdamagebonus;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetamarrnavybonus;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetcaldarinavybonus;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetcryostormbonus;
    /**
     * Cap for rigSetCryostormBonus: the number of Cryostorm modules a Cryostorm Synchronizer counts.
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(4)
    public int rigsetcryostormmaxmodules;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetdarkbloodbonus;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetdominationangelbonus;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetdreadguristasbonus;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetgallentenavybonus;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetminmatarfleetbonus;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsetshadowserpentisbonus;
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsettruesanshabonus;
    @HighIsGood(false)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigshieldarmorhullhitpointspenalty;
    @HighIsGood(false)
    @Stackable(false)
    @DefaultIntValue(0)
    public int rigsignatureradiusbonus;
    /**
     * 
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigsize;
    @HighIsGood(false)
    @Stackable(false)
    @DefaultIntValue(0)
    public int rigstasiswebresistance;
    @HighIsGood(false)
    @Stackable(true)
    @DefaultIntValue(0)
    public int rigtargetingrangepenalty;
    /**
     * Skill attribute for increasing strength of EW modules.
     */
    @HighIsGood(true)
    @Stackable(false)
    @DefaultRealValue(0.0)
    public double scanskillewstrengthbonus;
    /**
     * Autogenerated skill attribute, shieldCapacityBonus
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double shieldcapacitybonus;
    /**
     * Factor by which topspeed increases.
     */
    @HighIsGood(true)
    @Stackable(false)
    @DefaultRealValue(1.0)
    public double speedfactor;
    /**
     * 
     */
    @HighIsGood(false)
    @Stackable(false)
    @DefaultRealValue(0.0)
    public double thermaldamageresistancebonus;
    /**
     * Tracking Speed Bonus
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double trackingspeedbonus;
    /**
     * How much of the upgrade capacity is used when this is fitted to a ship.
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultIntValue(0)
    public int upgradecost;
    /**
     * Autogenerated skill attribute, velocityBonus
     */
    @HighIsGood(true)
    @Stackable(true)
    @DefaultRealValue(0.0)
    public double velocitybonus;
    public static final Set<Attribute> ATTRIBUTES = Collections.unmodifiableSet(new LinkedHashSet<>(Arrays.asList(new Attribute[] {UpgradeCost.INSTANCE, RigHiddenTurretDamageMultiplier.INSTANCE, RigHiddenMissileDamageMultiplier.INSTANCE, RigHybridTurretDamageBonus.INSTANCE, RigEnergyTurretDamageBonus.INSTANCE, RigProjectileTurretDamageBonus.INSTANCE, RigMissileLauncherDamageBonus.INSTANCE, MaxGroupFitted.INSTANCE, Hp.INSTANCE, RigSize.INSTANCE, RigSetCryostormBonus.INSTANCE, RigSetCryostormMaxModules.INSTANCE, RigCryostormOverloadBonusPerModule.INSTANCE, RigCryostormOverloadBonus.INSTANCE, RigCryostormHeatDamageBonus.INSTANCE, SpeedFactor.INSTANCE, RepairBonus.INSTANCE, RangeSkillBonus.INSTANCE, TechLevel.INSTANCE, RigSetAmarrNavyBonus.INSTANCE, RigSetCaldariNavyBonus.INSTANCE, RigSetGallenteNavyBonus.INSTANCE, RigSetMinmatarFleetBonus.INSTANCE, MaxTargetRangeBonus.INSTANCE, CapacitorCapacityBonus.INSTANCE, DurationSkillBonus.INSTANCE, VelocityBonus.INSTANCE, ScanSkillEwStrengthBonus.INSTANCE, CapNeedBonus.INSTANCE, HullHpBonus.INSTANCE, ArmorHpBonus.INSTANCE, ShieldCapacityBonus.INSTANCE, EmDamageResistanceBonus.INSTANCE, ExplosiveDamageResistanceBonus.INSTANCE, KineticDamageResistanceBonus.INSTANCE, ThermalDamageResistanceBonus.INSTANCE, FalloffBonus.INSTANCE, DroneDamageBonus.INSTANCE, RigSetDarkBloodBonus.INSTANCE, RigSetTrueSanshaBonus.INSTANCE, RigSetDreadGuristasBonus.INSTANCE, RigSetShadowSerpentisBonus.INSTANCE, RigSetDominationAngelBonus.INSTANCE, WarpSBonus.INSTANCE, RigNosferatuNeutralizerDrainAmount.INSTANCE, RigNosferatuNeutralizerDrainAmountOverheatingBonus.INSTANCE, Drawback.INSTANCE, RigNosferatuNeutralizerOptimalRange.INSTANCE, RigNosferatuNeutralizerFalloffRange.INSTANCE, RigCapRechargeTimePenalty.INSTANCE, RigAfterburnerSpeedBonus.INSTANCE, RigAfterburnerOverloadingBonus.INSTANCE, RigAfterburnerCapacitorCostPenalty.INSTANCE, RigStasisWebResistance.INSTANCE, MetaLevelOld.INSTANCE, RigTargetingRangePenalty.INSTANCE, RigDroneControlRangePenalty.INSTANCE, RigSignatureRadiusBonus.INSTANCE, TrackingSpeedBonus.INSTANCE, RigShieldArmorHullHitpointsPenalty.INSTANCE })));
    public static final RigSynchronizer.MetaGroup METAGROUP = new RigSynchronizer.MetaGroup();

    @Override
    public Number valueSet(Attribute attribute) {
        switch (attribute.getId()) {
            case 624:
            {
                return warpsbonus;
            }
            case 335:
            {
                return armorhpbonus;
            }
            case 317:
            {
                return capneedbonus;
            }
            case 1079:
            {
                return capacitorcapacitybonus;
            }
            case 1138:
            {
                return drawback;
            }
            case 1255:
            {
                return dronedamagebonus;
            }
            case 312:
            {
                return durationskillbonus;
            }
            case 984:
            {
                return emdamageresistancebonus;
            }
            case 985:
            {
                return explosivedamageresistancebonus;
            }
            case 349:
            {
                return falloffbonus;
            }
            case 327:
            {
                return hullhpbonus;
            }
            case 986:
            {
                return kineticdamageresistancebonus;
            }
            case 1544:
            {
                return maxgroupfitted;
            }
            case 309:
            {
                return maxtargetrangebonus;
            }
            case 294:
            {
                return rangeskillbonus;
            }
            case 806:
            {
                return repairbonus;
            }
            case 6392:
            {
                return rigafterburnercapacitorcostpenalty;
            }
            case 6390:
            {
                return rigafterburneroverloadingbonus;
            }
            case 6389:
            {
                return rigafterburnerspeedbonus;
            }
            case 6388:
            {
                return rigcaprechargetimepenalty;
            }
            case 6545:
            {
                return rigcryostormheatdamagebonus;
            }
            case 6543:
            {
                return rigcryostormoverloadbonus;
            }
            case 6542:
            {
                return rigcryostormoverloadbonuspermodule;
            }
            case 6397:
            {
                return rigdronecontrolrangepenalty;
            }
            case 6405:
            {
                return rigenergyturretdamagebonus;
            }
            case 6530:
            {
                return righiddenmissiledamagemultiplier;
            }
            case 6529:
            {
                return righiddenturretdamagemultiplier;
            }
            case 6404:
            {
                return righybridturretdamagebonus;
            }
            case 6407:
            {
                return rigmissilelauncherdamagebonus;
            }
            case 6384:
            {
                return rignosferatuneutralizerdrainamount;
            }
            case 6385:
            {
                return rignosferatuneutralizerdrainamountoverheatingbonus;
            }
            case 6387:
            {
                return rignosferatuneutralizerfalloffrange;
            }
            case 6386:
            {
                return rignosferatuneutralizeroptimalrange;
            }
            case 6406:
            {
                return rigprojectileturretdamagebonus;
            }
            case 6316:
            {
                return rigsetamarrnavybonus;
            }
            case 6317:
            {
                return rigsetcaldarinavybonus;
            }
            case 6540:
            {
                return rigsetcryostormbonus;
            }
            case 6541:
            {
                return rigsetcryostormmaxmodules;
            }
            case 6377:
            {
                return rigsetdarkbloodbonus;
            }
            case 6381:
            {
                return rigsetdominationangelbonus;
            }
            case 6379:
            {
                return rigsetdreadguristasbonus;
            }
            case 6318:
            {
                return rigsetgallentenavybonus;
            }
            case 6319:
            {
                return rigsetminmatarfleetbonus;
            }
            case 6380:
            {
                return rigsetshadowserpentisbonus;
            }
            case 6378:
            {
                return rigsettruesanshabonus;
            }
            case 6399:
            {
                return rigshieldarmorhullhitpointspenalty;
            }
            case 6398:
            {
                return rigsignatureradiusbonus;
            }
            case 1547:
            {
                return rigsize;
            }
            case 6393:
            {
                return rigstasiswebresistance;
            }
            case 6394:
            {
                return rigtargetingrangepenalty;
            }
            case 828:
            {
                return scanskillewstrengthbonus;
            }
            case 337:
            {
                return shieldcapacitybonus;
            }
            case 20:
            {
                return speedfactor;
            }
            case 987:
            {
                return thermaldamageresistancebonus;
            }
            case 767:
            {
                return trackingspeedbonus;
            }
            case 1153:
            {
                return upgradecost;
            }
            case 315:
            {
                return velocitybonus;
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
    public IMetaGroup<RigSynchronizer> getGroup() {
        return METAGROUP;
    }

    public static class MetaGroup
        implements IMetaGroup<RigSynchronizer>
    {
        public static final String RESOURCE_PATH = "SDE/types/module/RigSynchronizer.yaml";
        private Map<Integer, RigSynchronizer> cache = (null);

        @Override
        public IMetaCategory<? super RigSynchronizer> category() {
            return Module.METACAT;
        }

        @Override
        public int getGroupId() {
            return 5140;
        }

        @Override
        public String getName() {
            return "RigSynchronizer";
        }

        @Override
        public synchronized Map<Integer, RigSynchronizer> load() {
            if (cache == null) {
                try(final InputStreamReader reader = new InputStreamReader(RigSynchronizer.MetaGroup.class.getClassLoader().getResourceAsStream((RESOURCE_PATH)))) {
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
            public LinkedHashMap<Integer, RigSynchronizer> types;
        }
    }
}
