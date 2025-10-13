package com.github.mechalopa.strangebiomez.registry;

import java.util.function.Supplier;

import com.github.mechalopa.strangebiomez.StrangeBiomez;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.BuriedBoneFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.DeadCoralFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.LayeringFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.LichenPatchFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.ModColumnsFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.ModSpikeFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.PillarFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.SingleCoralFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.SkullPoleFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.AllowedPlacementConfiguration;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.BicolorMegabloomConfiguration;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.DeadCoralConfiguration;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.LayeringFeatureConfiguration;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.LichenPatchConfiguration;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.ModColumnsConfiguration;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.ModSpikeConfiguration;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.SkullPoleConfiguration;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.UnicolorMegabloomConfiguration;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.megabloom.AlliumMegabloomFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.megabloom.CornflowerMegabloomFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.megabloom.DaisyMegabloomFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.megabloom.DandelionMegabloomFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.megabloom.PoppyMegabloomFeature;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

@SuppressWarnings("removal")
public class ModBiomeFeatures
{
	private static final DeferredRegister<Feature<?>> REGISTRY = DeferredRegister.create(Registries.FEATURE, StrangeBiomez.MODID);

	public static final Supplier<Feature<AllowedPlacementConfiguration>> BURIED_BONE = REGISTRY.register("buried_bone", () -> new BuriedBoneFeature(AllowedPlacementConfiguration.CODEC));
	public static final Supplier<Feature<ModColumnsConfiguration>> COLUMNS = REGISTRY.register("columns", () -> new ModColumnsFeature(ModColumnsConfiguration.CODEC));
	public static final Supplier<Feature<DeadCoralConfiguration>> DEAD_CORAL = REGISTRY.register("dead_coral", () -> new DeadCoralFeature(DeadCoralConfiguration.CODEC));
	public static final Supplier<Feature<LayeringFeatureConfiguration>> LAYERING_FEATURE = REGISTRY.register("layering", () -> new LayeringFeature(LayeringFeatureConfiguration.CODEC));
	public static final Supplier<Feature<LichenPatchConfiguration>> LICHEN_PATCH = REGISTRY.register("lichen_patch", () -> new LichenPatchFeature(LichenPatchConfiguration.CODEC));
	public static final Supplier<Feature<SimpleBlockConfiguration>> PILLAR = REGISTRY.register("pillar", () -> new PillarFeature(SimpleBlockConfiguration.CODEC));
	public static final Supplier<Feature<AllowedPlacementConfiguration>> SINGLE_CORAL = REGISTRY.register("single_coral", () -> new SingleCoralFeature(AllowedPlacementConfiguration.CODEC));
	public static final Supplier<Feature<SkullPoleConfiguration>> SKULL_POLE = REGISTRY.register("skull_pole", () -> new SkullPoleFeature(SkullPoleConfiguration.CODEC));
	public static final Supplier<Feature<ModSpikeConfiguration>> SPIKE = REGISTRY.register("spike", () -> new ModSpikeFeature(ModSpikeConfiguration.CODEC));
	public static final Supplier<Feature<UnicolorMegabloomConfiguration>> ALLIUM_MEGABLOOM = REGISTRY.register("allium_megabloom", () -> new AlliumMegabloomFeature(UnicolorMegabloomConfiguration.CODEC));
	public static final Supplier<Feature<UnicolorMegabloomConfiguration>> CORNFLOWER_MEGABLOOM = REGISTRY.register("cornflower_megabloom", () -> new CornflowerMegabloomFeature(UnicolorMegabloomConfiguration.CODEC));
	public static final Supplier<Feature<BicolorMegabloomConfiguration>> DAISY_MEGABLOOM = REGISTRY.register("daisy_megabloom", () -> new DaisyMegabloomFeature(BicolorMegabloomConfiguration.CODEC));
	public static final Supplier<Feature<UnicolorMegabloomConfiguration>> DANDELION_MEGABLOOM = REGISTRY.register("dandelion_megabloom", () -> new DandelionMegabloomFeature(UnicolorMegabloomConfiguration.CODEC));
	public static final Supplier<Feature<UnicolorMegabloomConfiguration>> POPPY_MEGABLOOM = REGISTRY.register("poppy_megabloom", () -> new PoppyMegabloomFeature(UnicolorMegabloomConfiguration.CODEC));

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}