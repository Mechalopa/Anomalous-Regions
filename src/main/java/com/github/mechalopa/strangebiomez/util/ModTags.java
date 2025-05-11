package com.github.mechalopa.strangebiomez.util;

import com.github.mechalopa.strangebiomez.StrangeBiomez;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class ModTags
{
	public static final class BlockTags
	{
		public static final TagKey<Block> CONVERTABLE_TO_TWISTING_DEAD_BUSH = createBlockTag("convertable_to_twisting_dead_bush");
		public static final TagKey<Block> GENERATABLE_DEAD_CORAL_BLOCKS = createBlockTag("generatable_dead_coral_blocks");
		public static final TagKey<Block> GENERATABLE_DEAD_CORALS = createBlockTag("generatable_dead_corals");
		public static final TagKey<Block> GENERATABLE_DEAD_WALL_CORALS = createBlockTag("generatable_dead_wall_corals");
		public static final TagKey<Block> LICHEN = createBlockTag("lichen");
		public static final TagKey<Block> MEGABLOOM_GROW_BLOCK = createBlockTag("megabloom_grow_block");
		public static final TagKey<Block> MEGABLOOM_PETALS = createBlockTag("megabloom_petals");
		public static final TagKey<Block> TWISTING_DEAD_BUSH_MAY_PLACE_ON = createBlockTag("twisting_dead_bush_may_place_on");
	}

	public static final class BiomeTags
	{
		public static final TagKey<Biome> ALLOWS_UNDERGROUND_HUSK_SPAWNS = createBiomeTag("allows_underground_husk_spawns");
		public static final TagKey<Biome> ALLOWS_UNDERGROUND_STRAY_SPAWNS = createBiomeTag("allows_underground_stray_spawns");
		public static final TagKey<Biome> MOBS_SPAWN_EQUIPPED_WITH_CARVED_PUMPKIN = createBiomeTag("mobs_spawn_equipped_with_carved_pumpkin");
		public static final TagKey<Biome> PRODUCES_TWISTING_DEAD_BUSH = createBiomeTag("produces_twisting_dead_bush");
	}

	public static final class EnchantmentTags
	{
		public static final TagKey<Enchantment> PREVENTS_SILVER_SPROUTS_INFESTED_EFFECTS = createEnchantmentTag("prevents_silver_sprouts_infested_effects");
	}

	public static final class EntityTypeTags
	{
		public static final TagKey<EntityType<?>> CAN_SPAWN_EQUIPPED_WITH_CARVED_PUMPKIN = createEntityTypeTag("can_spawn_equipped_with_carved_pumpkin");
	}

	private static TagKey<Block> createBlockTag(String name)
	{
		return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(StrangeBiomez.MODID, name));
	}

	private static TagKey<Biome> createBiomeTag(String name)
	{
		return TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(StrangeBiomez.MODID, name));
	}

	private static TagKey<Enchantment> createEnchantmentTag(String name)
	{
		return TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(StrangeBiomez.MODID, name));
	}

	private static TagKey<EntityType<?>> createEntityTypeTag(String name)
	{
		return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(StrangeBiomez.MODID, name));
	}
}