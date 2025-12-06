package com.github.mechalopa.regionesanomalae.util;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class ModTags
{
	public static final class BlockTags
	{
		public static final TagKey<Block> GENERATABLE_DEAD_CORAL_BLOCKS = createBlockTag("generatable_dead_coral_blocks");
		public static final TagKey<Block> GENERATABLE_DEAD_CORALS = createBlockTag("generatable_dead_corals");
		public static final TagKey<Block> GENERATABLE_DEAD_WALL_CORALS = createBlockTag("generatable_dead_wall_corals");
		public static final TagKey<Block> GLOWCAP_BLOCKS = createBlockTag("glowcap_blocks");
		public static final TagKey<Block> GLOWCAP_STEMS = createBlockTag("glowcap_stems");
		public static final TagKey<Block> GRIM_IRIS_PLANTABLE_ON = createBlockTag("grim_iris_plantable_on");
		public static final TagKey<Block> GROWABLE_TO_ALLIUM_MEGABLOOM = createBlockTag("growable_to_allium_megabloom");
		public static final TagKey<Block> GROWABLE_TO_CORNFLOWER_MEGABLOOM = createBlockTag("growable_to_cornflower_megabloom");
		public static final TagKey<Block> GROWABLE_TO_DAISY_MEGABLOOM = createBlockTag("growable_to_daisy_megabloom");
		public static final TagKey<Block> GROWABLE_TO_DANDELION_MEGABLOOM = createBlockTag("growable_to_dandelion_megabloom");
		public static final TagKey<Block> GROWABLE_TO_POPPY_MEGABLOOM = createBlockTag("growable_to_poppy_megabloom");
		public static final TagKey<Block> LICHEN = createBlockTag("lichen");
		public static final TagKey<Block> MEGABLOOMING_SOILS = createBlockTag("megablooming_soils");
		public static final TagKey<Block> MEGABLOOM_PETALS = createBlockTag("megabloom_petals");
		public static final TagKey<Block> REPLACEABLE_BY_HUGE_GLOWCAPS = createBlockTag("replaceable_by_huge_glowcaps");
		public static final TagKey<Block> REPLACEABLE_BY_MEGABLOOMS = createBlockTag("replaceable_by_megablooms");
		public static final TagKey<Block> REPLACEABLE_BY_PLANTED_HUGE_GLOWCAPS = createBlockTag("replaceable_by_planted_huge_glowcaps");
		public static final TagKey<Block> SOUL_LYCORIS_PLANTABLE_ON = createBlockTag("soul_lycoris_plantable_on");
		public static final TagKey<Block> SPELLFLOWER_PLANTABLE_ON = createBlockTag("spellflower_plantable_on");
		public static final TagKey<Block> TWISTING_DEAD_BUSH_MAY_PLACE_ON = createBlockTag("twisting_dead_bush_may_place_on");
	}

	public static final class BiomeTags
	{
		public static final TagKey<Biome> MOBS_SPAWN_EQUIPPED_WITH_CARVED_PUMPKIN = createBiomeTag("mobs_spawn_equipped_with_carved_pumpkin");
	}

	public static final class EntityTypeTags
	{
		public static final TagKey<EntityType<?>> CAN_SPAWN_EQUIPPED_WITH_CARVED_PUMPKIN = createEntityTypeTag("can_spawn_equipped_with_carved_pumpkin");
	}

	public static final class ItemTags
	{
		public static final TagKey<Item> DYE_DUPLICATION_INGREDIENTS = createItemTag("dye_duplication_ingredients");
	}

	private static TagKey<Block> createBlockTag(String name)
	{
		return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(RegionesAnomalae.MODID, name));
	}

	private static TagKey<Biome> createBiomeTag(String name)
	{
		return TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(RegionesAnomalae.MODID, name));
	}

	private static TagKey<EntityType<?>> createEntityTypeTag(String name)
	{
		return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(RegionesAnomalae.MODID, name));
	}

	private static TagKey<Item> createItemTag(String name)
	{
		return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(RegionesAnomalae.MODID, name));
	}
}