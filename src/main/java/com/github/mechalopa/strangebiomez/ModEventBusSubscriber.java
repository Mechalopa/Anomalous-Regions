package com.github.mechalopa.strangebiomez;

import com.github.mechalopa.strangebiomez.registry.ModBiomes;
import com.github.mechalopa.strangebiomez.registry.ModDataMaps;
import com.github.mechalopa.strangebiomez.util.ModTags;
import com.github.mechalopa.strangebiomez.world.level.levelgen.ModOverworldSurfaceRule;
import com.terraformersmc.biolith.api.biome.BiomePlacement;
import com.terraformersmc.biolith.api.surface.SurfaceGeneration;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;

@EventBusSubscriber(modid = StrangeBiomez.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ModEventBusSubscriber
{
	@SubscribeEvent
	public static void setup(final FMLCommonSetupEvent event)
	{
		event.enqueueWork(() -> {
			registerBiomePlacements();
			registerSurfaceRules();
		});
	}

	public static void registerBiomePlacements()
	{
		BiomePlacement.replaceOverworld(Biomes.BADLANDS, ModBiomes.ELDRITCH_VALLEY, 0.2D);
		BiomePlacement.replaceOverworld(Biomes.OLD_GROWTH_SPRUCE_TAIGA, ModBiomes.HAUNTED_WOODS, 0.25D);
		BiomePlacement.replaceOverworld(Biomes.FROZEN_PEAKS, ModBiomes.INSANE_PEAKS, 0.3D);
		BiomePlacement.replaceOverworld(Biomes.FOREST, ModBiomes.MAGICAL_FOREST, 0.15D);
		BiomePlacement.replaceOverworld(Biomes.PLAINS, ModBiomes.MEGABLOOM_GARDEN, 0.15D);
		BiomePlacement.replaceOverworld(Biomes.TAIGA, ModBiomes.PUMPKIN_FIELDS, 0.15D);

		BiomePlacement.addOverworld(ModBiomes.SPIKY_REEFS, new Climate.ParameterPoint(Climate.Parameter.span(-0.45F, 0.55F), Climate.Parameter.span(-1.0F, 0.3F), Climate.Parameter.span(-0.39F, -0.19F), Climate.Parameter.span(-1.0F, 0.55F), Climate.Parameter.point(0.0F), Climate.Parameter.span(0.2F, 0.7F), 0L));

//		BiomePlacement.addOverworld(ModBiomes.INSANE_PEAKS, new Climate.ParameterPoint(Climate.Parameter.span(-1.0F, 1.0F), Climate.Parameter.span(-1.0F, -0.1F), Climate.Parameter.span(0.03F, 1.0F), Climate.Parameter.span(-1.0F, -0.78F), Climate.Parameter.point(0.0F), Climate.Parameter.span(0.2F, 1.0F), 0L));
//		BiomePlacement.addOverworld(ModBiomes.SUBTERRANEAN_DEN, new Climate.ParameterPoint(Climate.Parameter.span(-1.0F, 1.0F), Climate.Parameter.span(-1.0F, 1.0F), Climate.Parameter.span(0.3F, 0.7F), Climate.Parameter.span(-1.0F, 0.55F), Climate.Parameter.point(0.9F), Climate.Parameter.point(0.7F), 0L));
	}

	public static void registerSurfaceRules()
	{
		SurfaceGeneration.addOverworldSurfaceRules(ResourceLocation.fromNamespaceAndPath(StrangeBiomez.MODID, "surface_rules"), ModOverworldSurfaceRule.rules());
	}

	@SubscribeEvent
	public static void registerSpawnPlacements(final RegisterSpawnPlacementsEvent event)
	{
		event.register(EntityType.HUSK, (entityType, level, spawnType, pos, random) -> checkNewHuskSpawnRules(entityType, level, spawnType, pos, random), RegisterSpawnPlacementsEvent.Operation.REPLACE);
		event.register(EntityType.STRAY, (entityType, level, spawnType, pos, random) -> checkNewStraySpawnRules(entityType, level, spawnType, pos, random), RegisterSpawnPlacementsEvent.Operation.REPLACE);
	}

	public static boolean checkNewHuskSpawnRules(EntityType<? extends Monster> husk, ServerLevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random)
	{
		return Monster.checkMonsterSpawnRules(husk, level, spawnType, pos, random) && (MobSpawnType.isSpawner(spawnType) || level.canSeeSky(pos) || level.getBiome(pos).is(ModTags.BiomeTags.ALLOWS_UNDERGROUND_HUSK_SPAWNS));
	}

	public static boolean checkNewStraySpawnRules(EntityType<? extends Monster> stray, ServerLevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource random)
	{
		BlockPos blockpos = pos;

		do
		{
			blockpos = blockpos.above();
		}
		while (level.getBlockState(blockpos).is(Blocks.POWDER_SNOW));

		return Monster.checkMonsterSpawnRules(stray, level, spawnType, pos, random) && (MobSpawnType.isSpawner(spawnType) || level.canSeeSky(blockpos.below()) || level.getBiome(blockpos.below()).is(ModTags.BiomeTags.ALLOWS_UNDERGROUND_STRAY_SPAWNS));
	}

	@SubscribeEvent
	public static void registerDataMaps(final RegisterDataMapTypesEvent event)
	{
		event.register(ModDataMaps.EXTRA_MONSTER_ROOM_MOBS);
	}
}