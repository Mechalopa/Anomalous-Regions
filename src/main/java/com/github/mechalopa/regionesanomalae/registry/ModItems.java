package com.github.mechalopa.regionesanomalae.registry;

import java.util.function.Supplier;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.github.mechalopa.regionesanomalae.world.item.MegabloomingFertilizerItem;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems
{
	private static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(Registries.ITEM, RegionesAnomalae.MODID);

	public static final Supplier<Item> MYSTICAL_BIRCH_LEAVES = REGISTRY.register("mystical_birch_leaves", () -> createBlockItem(ModBlocks.MYSTICAL_BIRCH_LEAVES.get()));
	public static final Supplier<Item> MYSTICAL_BIRCH_SAPLING = REGISTRY.register("mystical_birch_sapling", () -> createBlockItem(ModBlocks.MYSTICAL_BIRCH_SAPLING.get()));
	public static final Supplier<Item> SPOOKY_SPRUCE_LOG = REGISTRY.register("spooky_spruce_log", () -> createBlockItem(ModBlocks.SPOOKY_SPRUCE_LOG.get()));
	public static final Supplier<Item> SPOOKY_SPRUCE_WOOD = REGISTRY.register("spooky_spruce_wood", () -> createBlockItem(ModBlocks.SPOOKY_SPRUCE_WOOD.get()));
	public static final Supplier<Item> SPOOKY_SPRUCE_LEAVES = REGISTRY.register("spooky_spruce_leaves", () -> createBlockItem(ModBlocks.SPOOKY_SPRUCE_LEAVES.get()));
	public static final Supplier<Item> SPOOKY_SPRUCE_SAPLING = REGISTRY.register("spooky_spruce_sapling", () -> createBlockItem(ModBlocks.SPOOKY_SPRUCE_SAPLING.get()));
	public static final Supplier<Item> UMBRAL_LEAVES = REGISTRY.register("umbral_leaves", () -> createBlockItem(ModBlocks.UMBRAL_LEAVES.get()));
	public static final Supplier<Item> UMBRAL_TREE_SAPLING = REGISTRY.register("umbral_tree_sapling", () -> createBlockItem(ModBlocks.UMBRAL_TREE_SAPLING.get()));
	public static final Supplier<Item> MEGABLOOM_STEM = REGISTRY.register("megabloom_stem", () -> createBlockItem(ModBlocks.MEGABLOOM_STEM.get()));
	public static final Supplier<Item> WHITE_MEGABLOOM_PETAL = REGISTRY.register("white_megabloom_petal", () -> createBlockItem(ModBlocks.WHITE_MEGABLOOM_PETAL.get()));
	public static final Supplier<Item> RED_MEGABLOOM_PETAL = REGISTRY.register("red_megabloom_petal", () -> createBlockItem(ModBlocks.RED_MEGABLOOM_PETAL.get()));
	public static final Supplier<Item> ORANGE_MEGABLOOM_PETAL = REGISTRY.register("orange_megabloom_petal", () -> createBlockItem(ModBlocks.ORANGE_MEGABLOOM_PETAL.get()));
	public static final Supplier<Item> YELLOW_MEGABLOOM_PETAL = REGISTRY.register("yellow_megabloom_petal", () -> createBlockItem(ModBlocks.YELLOW_MEGABLOOM_PETAL.get()));
	public static final Supplier<Item> BLUE_MEGABLOOM_PETAL = REGISTRY.register("blue_megabloom_petal", () -> createBlockItem(ModBlocks.BLUE_MEGABLOOM_PETAL.get()));
	public static final Supplier<Item> MAGENTA_MEGABLOOM_PETAL = REGISTRY.register("magenta_megabloom_petal", () -> createBlockItem(ModBlocks.MAGENTA_MEGABLOOM_PETAL.get()));
	public static final Supplier<Item> PINK_MEGABLOOM_PETAL = REGISTRY.register("pink_megabloom_petal", () -> createBlockItem(ModBlocks.PINK_MEGABLOOM_PETAL.get()));
	public static final Supplier<Item> CURLY_GRASS = REGISTRY.register("curly_grass", () -> createBlockItem(ModBlocks.CURLY_GRASS.get()));
	public static final Supplier<Item> TALL_CURLY_GRASS = REGISTRY.register("tall_curly_grass", () -> createDoubleHighBlockItem(ModBlocks.TALL_CURLY_GRASS.get()));
	public static final Supplier<Item> SHORT_GLITTER_GRASS = REGISTRY.register("short_glitter_grass", () -> createBlockItem(ModBlocks.SHORT_GLITTER_GRASS.get()));
	public static final Supplier<Item> TALL_GLITTER_GRASS = REGISTRY.register("tall_glitter_grass", () -> createDoubleHighBlockItem(ModBlocks.TALL_GLITTER_GRASS.get()));
	public static final Supplier<Item> SCARY_DEAD_BUSH = REGISTRY.register("scary_dead_bush", () -> createDoubleHighBlockItem(ModBlocks.SCARY_DEAD_BUSH.get()));
	public static final Supplier<Item> TWISTING_DEAD_BUSH = REGISTRY.register("twisting_dead_bush", () -> createDoubleHighBlockItem(ModBlocks.TWISTING_DEAD_BUSH.get()));
	public static final Supplier<Item> SPELLFLOWER = REGISTRY.register("spellflower", () -> createBlockItem(ModBlocks.SPELLFLOWER.get()));
	public static final Supplier<Item> BUBBLEBUD = REGISTRY.register("bubblebud", () -> createBlockItem(ModBlocks.BUBBLEBUD.get()));
	public static final Supplier<Item> GHOSTLY_ARUM = REGISTRY.register("ghostly_arum", () -> createBlockItem(ModBlocks.GHOSTLY_ARUM.get()));
	public static final Supplier<Item> SOUL_LYCORIS = REGISTRY.register("soul_lycoris", () -> createBlockItem(ModBlocks.SOUL_LYCORIS.get())); //kesu
	public static final Supplier<Item> GOOD_LUPINE = REGISTRY.register("good_lupine", () -> createBlockItem(ModBlocks.GOOD_LUPINE.get()));
	public static final Supplier<Item> GRIM_IRIS = REGISTRY.register("grim_iris", () -> createDoubleHighBlockItem(ModBlocks.GRIM_IRIS.get())); //kesu
	public static final Supplier<Item> RAINBOW_PETALS = REGISTRY.register("rainbow_petals", () -> createBlockItem(ModBlocks.RAINBOW_PETALS.get()));
	public static final Supplier<Item> UMBRAFFLESIA = REGISTRY.register("umbrafflesia", () -> createBlockItem(ModBlocks.UMBRAFFLESIA.get()));
	public static final Supplier<Item> GOOD_CACTUS = REGISTRY.register("good_cactus", () -> createBlockItem(ModBlocks.GOOD_CACTUS.get()));
	public static final Supplier<Item> LIME_GLOWCAP_STEM = REGISTRY.register("lime_glowcap_stem", () -> createBlockItem(ModBlocks.LIME_GLOWCAP_STEM.get()));
	public static final Supplier<Item> LIME_GLOWCAP_BLOCK = REGISTRY.register("lime_glowcap_block", () -> createBlockItem(ModBlocks.LIME_GLOWCAP_BLOCK.get()));
	public static final Supplier<Item> LIME_GLOWCAP = REGISTRY.register("lime_glowcap", () -> createBlockItem(ModBlocks.LIME_GLOWCAP.get()));
	public static final Supplier<Item> TALL_LIME_GLOWCAP = REGISTRY.register("tall_lime_glowcap", () -> createDoubleHighBlockItem(ModBlocks.TALL_LIME_GLOWCAP.get()));
	public static final Supplier<Item> SKYBLUE_GLOWCAP_STEM = REGISTRY.register("skyblue_glowcap_stem", () -> createBlockItem(ModBlocks.SKYBLUE_GLOWCAP_STEM.get()));
	public static final Supplier<Item> SKYBLUE_GLOWCAP_BLOCK = REGISTRY.register("skyblue_glowcap_block", () -> createBlockItem(ModBlocks.SKYBLUE_GLOWCAP_BLOCK.get()));
	public static final Supplier<Item> SKYBLUE_GLOWCAP = REGISTRY.register("skyblue_glowcap", () -> createBlockItem(ModBlocks.SKYBLUE_GLOWCAP.get()));
	public static final Supplier<Item> TALL_SKYBLUE_GLOWCAP = REGISTRY.register("tall_skyblue_glowcap", () -> createDoubleHighBlockItem(ModBlocks.TALL_SKYBLUE_GLOWCAP.get()));
	public static final Supplier<Item> PINK_GLOWCAP_STEM = REGISTRY.register("pink_glowcap_stem", () -> createBlockItem(ModBlocks.PINK_GLOWCAP_STEM.get()));
	public static final Supplier<Item> PINK_GLOWCAP_BLOCK = REGISTRY.register("pink_glowcap_block", () -> createBlockItem(ModBlocks.PINK_GLOWCAP_BLOCK.get()));
	public static final Supplier<Item> PINK_GLOWCAP = REGISTRY.register("pink_glowcap", () -> createBlockItem(ModBlocks.PINK_GLOWCAP.get()));
	public static final Supplier<Item> TALL_PINK_GLOWCAP = REGISTRY.register("tall_pink_glowcap", () -> createDoubleHighBlockItem(ModBlocks.TALL_PINK_GLOWCAP.get()));
	public static final Supplier<Item> GHOST_LICHEN = REGISTRY.register("ghost_lichen", () -> createBlockItem(ModBlocks.GHOST_LICHEN.get())); //kesu
	public static final Supplier<Item> STARING_LICHEN = REGISTRY.register("staring_lichen", () -> createBlockItem(ModBlocks.STARING_LICHEN.get()));
	public static final Supplier<Item> BASALTIC_FUMAROLE = REGISTRY.register("basaltic_fumarole", () -> createBlockItem(ModBlocks.BASALTIC_FUMAROLE.get()));

	public static final Supplier<Item> MEGABLOOMING_FERTILIZER = REGISTRY.register("megablooming_fertilizer", () -> new MegabloomingFertilizerItem(new Item.Properties()));
	public static final Supplier<Item> CHROMATIC_ESSENCE = REGISTRY.register("chromatic_essence", () -> new Item(new Item.Properties()));

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}

	private static BlockItem createBlockItem(Block block)
	{
		return new BlockItem(block, new Item.Properties());
	}

	private static DoubleHighBlockItem createDoubleHighBlockItem(Block block)
	{
		return new DoubleHighBlockItem(block, new Item.Properties());
	}

	public static DeferredRegister<Item> getItemRegistry()
	{
		return REGISTRY;
	}
}