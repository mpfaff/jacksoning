package dev.pfaff.jacksoning.items;

import dev.pfaff.jacksoning.items.abilities.*;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

import static dev.pfaff.jacksoning.Constants.MOD_ID;
import static dev.pfaff.jacksoning.items.abilities.AbilityItem.REPAIR_TIME;
import static net.minecraft.component.DataComponentTypes.DAMAGE;
import static net.minecraft.component.DataComponentTypes.MAX_DAMAGE;

public final class Items {
	public static final Item CURRENCY = net.minecraft.item.Items.EMERALD;

	public static final Item COMMAND_TEST = register("command_test", CommandTestAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 128)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 1));

	public static final Item ANT = register("ant", AntAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20));

	public static final Item BEAT_IT = register("beat_it", BeatItAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 60 * 3));
	public static final Item No_One_Wants_To_Be_Defeated = register("no_one_wants_to_be_defeated", NoOneWantsToBeDefeatedAbililtyItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 60 * 3));

	public static final Item They_Will_Kick_You_And_They_Will_Beat_You = register("they_will_kick_you_and_they_will_beat_you", TheyWillKickYouAndTheyWillBeatYouAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 60 * 3));

	public static final Item CBT = register("cbt", settings -> new CBTAbilityItem(false, settings), new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 60 * 3));

	public static final Item CBT_DISPOSABLE = register("cbt_disposable",
			CBTDisposableAbilityItem::new, new Item.Settings());


	public static final Item CBB = register("cbb", BCGAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 60 * 3));

	public static final Item PILLARBUILDDISPOSABLE = register("pillar_build_kit_disposable",
			BuildDeepslatePillarDisposableItem::new, new Item.Settings());
	public static final Item BUBBLEBUILDDISPOSABLE = register("bubble_build_kit_disposable",
			BuildBubbleDisposableItem::new, new Item.Settings());
	public static final Item CUMLBUILDDISPOSABLE = register("cum_kingdom_build_kit_disposable",
			BuildCumBigDisposableItem::new, new Item.Settings());
	public static final Item CUMSBUILDDISPOSABLE = register("cums_build_kit_disposable",
			BuildCumSmallDisposableItem::new, new Item.Settings());
	public static final Item FLOORBUILDDISPOSABLE = register("floor_soul_soil_build_kit_disposable",
			BuildSoulSoilFloorDisposableItem::new, new Item.Settings());
	public static final Item DRAINBUILDDISPOSABLE = register("drain_build_kit_disposable",
			BuildDrainDisposableItem::new, new Item.Settings());
	public static final Item ELEVATORBUILDDISPOSABLE = register("elevator_build_kit_disposable",
			BuildElevatorDisposableItem::new, new Item.Settings());
	public static final Item MAGMAFLOORBUILDDISPOSABLE = register("magma_floor_build_kit_disposable",
			BuildMagmaFloorDisposableItem::new, new Item.Settings());
//	public static final Item BUILDDISPOSABLE = register("_build_kit_disposable",
//			Build::new, new Item.Settings());

	public static final Item CHAINMAILARMORKITDISPOSABLE = register("chainmail_armor_kit_disposable",
			ChainmailArmorKitDisposableAbilityItem::new, new Item.Settings());
	public static final Item IAFLSWMDISPOSABLE = register("i_always_feel_like_disposable",
			IAFLSWMDisposableAbilityItem::new, new Item.Settings());
	public static final Item WHEREISHEDISPOSABLE = register("where_is_he_disposable",
			WhereIsHeDisposableAbilityItem::new, new Item.Settings());

	public static final Item RAINWEATHERDISPOSABLE = register("rain_weather_disposable",
			WeatherRainDisposabletem::new, new Item.Settings());
	public static final Item CLEARWEATHERDISPOSABLE  = register("clear_weather_disposable",
			WeatherClearDisposabletem::new, new Item.Settings());




	public static final Item AQUA_AFFINITY_ENCHANT = register("aqua_affinity_enchant", EnchantAquaAffinityAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 128)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 1));
	public static final Item DEPTH_STRIDER_ENCHANT = register("depth_strider_enchant", EnchantDepthStriderAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 128)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 1));
	public static final Item FEATHER_FALLING_ENCHANT = register("feather_falling_enchant", EnchantFeatherFallingAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 128)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 1));
	public static final Item FIRE_ASPECT_ENCHANT = register("fire_aspect_enchant", EnchantFireAspectAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 128)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 1));
	public static final Item FLAME_ENCHANT = register("flame_enchant", EnchantFlameAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 128)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 1));
	public static final Item FROST_WALKER_ENCHANT = register("frost_walker_enchant", EnchantFrostWalkerAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 128)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 1));
	public static final Item MULTISHOT_ENCHANT = register("multishot_enchant", EnchantMultishotAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 128)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 1));
	public static final Item PIERCING_ENCHANT = register("piercing_enchant", EnchantPiercingAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 128)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 1));
	public static final Item SOUL_SPEED_ENCHANT = register("soul_speed_enchant", EnchantSoulSpeedAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 128)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 1));
	public static final Item SWEEPING_EDGE_ENCHANT = register("sweeping_edge_enchant", EnchantSweepingEdgeAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 128)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 1));
	public static final Item SWIFT_SNEAK_ENCHANT = register("swift_sneak_enchant", EnchantSwiftSneakAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 128)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 1));


	public static final Item TEAM_AQUA_AFFINITY_ENCHANT = register("team_aqua_affinity_enchant", TeamEnchantAquaAffinityAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 24*60*60*20));
	public static final Item TEAM_DEPTH_STRIDER_ENCHANT = register("team_depth_strider_enchant", TeamEnchantDepthStriderAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 24*60*60*20));
	public static final Item TEAM_FROST_WALKER_ENCHANT = register("team_frost_walker_enchant", TeamEnchantFrostWalkerAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 24*60*60*20));
	public static final Item TEAM_SOUL_SPEED_ENCHANT = register("team_soul_speed_enchant", TeamEnchantSoulSpeedAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 24*60*60*20));
	public static final Item TEAM_SWIFT_SNEAK_ENCHANT = register("team_swift_sneak_enchant", TeamEnchantSwiftSneakAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 24*60*60*20));


	public static final Item BEACON_CONDUIT_UN= register("beacon_conduit_un", SummonUNBeaconConduitDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_FIRE_RESIST_UN= register("beacon_fire_resist_un", SummonUNBeaconFireResistanceDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_RESIST_UN= register("beacon_resist_un", SummonUNBeaconResistanceDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_REGEN_UN= register("beacon_regen_un", SummonUNBeaconRegenDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_HASTE_UN= register("beacon_haste_un", SummonUNBeaconHasteDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_SLOW_UN= register("beacon_slow_un", SummonUNBeaconSlowDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_SPEED_UN= register("beacon_speed_un", SummonUNBeaconSpeedDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_STRENGTH_UN= register("beacon_strength_un", SummonUNBeaconStrengthDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_CONDUIT_MJ= register("beacon_conduit_mj", SummonMJBeaconConduitDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_FIRE_RESIST_MJ = register("beacon_fire_resist_mj", SummonMJBeaconFireResistanceDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_RESIST_MJ= register("beacon_resist_mj", SummonMJBeaconResistanceDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_REGEN_MJ= register("beacon_regen_mj", SummonMJBeaconRegenDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_HASTE_MJ= register("beacon_haste_mj", SummonMJBeaconHasteDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_SLOW_MJ= register("beacon_slow_mj", SummonMJBeaconSlowDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_SPEED_MJ= register("beacon_speed_mj", SummonMJBeaconSpeedDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_STRENGTH_MJ= register("beacon_strength_mj", SummonMJBeaconStrengthDisposableAbilityItem::new, new Item.Settings());
	public static final Item BEACON_DRY= register("beacon_dry", SummonNeutralBeaconDryDisposableAbilityItem::new, new Item.Settings());

	public static final Item MINER_MJ= register("miner_mj", SummonMJMinerDisposableItem::new, new Item.Settings());


	public static final Item TURRET_1_UN= register("turret_1_un", SummonUNTurret1DisposableItem::new, new Item.Settings());
	public static final Item TURRET_2_UN= register("turret_2_un", SummonUNTurret2DisposableItem::new, new Item.Settings());
	public static final Item TURRET_3_UN= register("turret_3_un", SummonUNTurret3DisposableItem::new, new Item.Settings());
	public static final Item TURRET_4_UN= register("turret_4_un", SummonUNTurret4DisposableItem::new, new Item.Settings());
	public static final Item TURRET_5_UN= register("turret_5_un", SummonUNTurret5DisposableItem::new, new Item.Settings());
	public static final Item TURRET_6_UN= register("turret_6_un", SummonUNTurret6DisposableItem::new, new Item.Settings());
	public static final Item TURRET_5_MJ= register("turret_5_mj", SummonMJTurret5DisposableItem::new, new Item.Settings());

//	public static final Item MELEE_SQUAD_FLARE= register("melee_squad_flare", SummonCityGuardDisposableItem::new, new Item.Settings());
	public static final Item MELEE_SQUAD_FLARE= register("melee_squad_flare", SummonCityGuardMeleeDisposableItem::new, new Item.Settings());
	public static final Item INFANTRY_SQUAD_FLARE= register("infantry_squad_flare", SummonCityGuardInfantryDisposableItem::new, new Item.Settings());
	public static final Item RAM_SQUAD_FLARE= register("ram_squad_flare", SummonCityGuardRamDisposableItem::new, new Item.Settings());
	public static final Item MORTAR_SQUAD_FLARE= register("mortar_squad_flare", SummonCityGuardMortarDisposableItem::new, new Item.Settings());


	public static final Item SELECT_BUILDER= register("builder_select", SelectClassBuilderDisposableItem::new, new Item.Settings());
	public static final Item SELECT_MINER= register("miner_select", SelectClassMinerDisposableItem::new, new Item.Settings());
	public static final Item SELECT_WARLORD= register("warlord_select", SelectClassWarlordDisposableItem::new, new Item.Settings());

	public static final Item SELECT_NONE= register("none_select", SelectOriginNoneDisposableItem::new, new Item.Settings());
	public static final Item SELECT_ANT= register("ant_select", SelectOriginAntDisposableItem::new, new Item.Settings());
	public static final Item SELECT_ELYTRIAN= register("elytrian_select", SelectOriginElytrianDisposableItem::new, new Item.Settings());
	public static final Item SELECT_GHOST= register("ghost_select", SelectOriginGhostDisposableItem::new, new Item.Settings());
	public static final Item SELECT_MERCHANT= register("merchant_select", SelectOriginMerchantDisposableItem::new, new Item.Settings());
	public static final Item SELECT_RTK= register("rtk_select", SelectOriginRTKDisposableItem::new, new Item.Settings());



	public static final Item FEELIN_FEELIN_GOOD = register("feelin_feelin_good", FeelinFeelinGoodAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 50));

	public static final Item MAN_IN_THE_MIRROR = register("man_in_the_mirror", ManInTheMirrorAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 60 * 3));

	public static final Item LIFT_YOURSELF = register("lift_yourself", LiftYourselfAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 60 * 3));

	public static final Item MAKE_THE_CHANGE = register("make_the_change", MakeTheChangeAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20* 60 * 1));

	public static final Item NEVER_FORGET_WHAT_WE_HAD = register("never_forget_what_we_had", NeverForgetWhatWeHadAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 60 * 2));
	public static final Item YOUNG_AND_INNOCENT = register("young_and_innocent", YoungAndInnocentAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 60 * 1));
	public static final Item ALL_THE_THINGS_THAT_WE_SAID = register("all_the_things_that_we_said", AllTheThingsThatWeSaidAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 16)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 10 * 1));

	public static final Item MINECART = register("minecart", MinecartAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20));

	public static final Item MINING_FOCUS = register("mining_focus", MiningFocusAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 2)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 40));

	public static final Item OH_MY_GOD_WERE_DOOMED = register("oh_my_god_were_doomed", OMGAbililtyItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 40));

	public static final Item CLOSE_WINGS = register("close_wings", CloseWingsAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 1));

	public static final Item EAT_THIS = register("eat_this", EatThisAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 120 * 20));


	public static final Item RALLY = register("rally", RallyAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 1)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 60 * 3));

	public static final Item TEST_ABILITY = register("test_ability", TestAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 4)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 40));

	public static final Item YOW = register("yow", YowAbilityItem::new, new Item.Settings()
			.component(MAX_DAMAGE, 4)
			.component(DAMAGE, 0)
			.component(REPAIR_TIME, 20 * 60 * 3));

	private static RegistryKey<Item> keyOfItem(String name) {
		return RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, name));
	}

	private static <T extends Item> T register(String name, Function<Item.Settings, T> itemFactory, Item.Settings settings) {
		var key = keyOfItem(name);
		return Registry.register(Registries.ITEM, key.getValue(), itemFactory.apply(settings.registryKey(key)));
	}

	public static void initialize() {}
}
