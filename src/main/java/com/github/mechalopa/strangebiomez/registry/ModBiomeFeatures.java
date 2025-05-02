package com.github.mechalopa.strangebiomez.registry;

import java.util.function.Supplier;

import com.github.mechalopa.strangebiomez.StrangeBiomez;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.DeadCoralFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.ExtraMonsterRoomFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.ModSpikeFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.PillarFeature;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.DeadCoralConfiguration;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.ExtraMonsterRoomConfiguration;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.MegabloomConfiguration;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.ModSpikeConfiguration;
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

public class ModBiomeFeatures
{
	private static final DeferredRegister<Feature<?>> REGISTRY = DeferredRegister.create(Registries.FEATURE, StrangeBiomez.MODID);

	public static final Supplier<Feature<DeadCoralConfiguration>> DEAD_CORAL = REGISTRY.register("dead_coral", () -> new DeadCoralFeature(DeadCoralConfiguration.CODEC));
	public static final Supplier<Feature<ExtraMonsterRoomConfiguration>> EXTRA_MONSTER_ROOM = REGISTRY.register("extra_monster_room", () -> new ExtraMonsterRoomFeature(ExtraMonsterRoomConfiguration.CODEC));
	public static final Supplier<Feature<SimpleBlockConfiguration>> PILLAR = REGISTRY.register("pillar", () -> new PillarFeature(SimpleBlockConfiguration.CODEC));
	public static final Supplier<Feature<ModSpikeConfiguration>> SPIKE = REGISTRY.register("spike", () -> new ModSpikeFeature(ModSpikeConfiguration.CODEC));
	public static final Supplier<Feature<MegabloomConfiguration>> ALLIUM_MEGABLOOM = REGISTRY.register("allium_megabloom", () -> new AlliumMegabloomFeature(MegabloomConfiguration.CODEC));
	public static final Supplier<Feature<MegabloomConfiguration>> CORNFLOWER_MEGABLOOM = REGISTRY.register("cornflower_megabloom", () -> new CornflowerMegabloomFeature(MegabloomConfiguration.CODEC));
	public static final Supplier<Feature<MegabloomConfiguration>> DAISY_MEGABLOOM = REGISTRY.register("daisy_megabloom", () -> new DaisyMegabloomFeature(MegabloomConfiguration.CODEC));
	public static final Supplier<Feature<MegabloomConfiguration>> DANDELION_MEGABLOOM = REGISTRY.register("dandelion_megabloom", () -> new DandelionMegabloomFeature(MegabloomConfiguration.CODEC));
	public static final Supplier<Feature<MegabloomConfiguration>> POPPY_MEGABLOOM = REGISTRY.register("poppy_megabloom", () -> new PoppyMegabloomFeature(MegabloomConfiguration.CODEC));

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}