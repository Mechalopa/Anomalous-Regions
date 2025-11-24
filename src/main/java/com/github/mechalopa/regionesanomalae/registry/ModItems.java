package com.github.mechalopa.regionesanomalae.registry;

import java.util.function.Supplier;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.github.mechalopa.regionesanomalae.world.item.MegabloomingFertilizerItem;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems
{
	private static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(Registries.ITEM, RegionesAnomalae.MODID);

	public static final Supplier<Item> MYSTICAL_BIRCH_LEAVES = REGISTRY.register("mystical_birch_leaves", () -> new BlockItem(ModBlocks.MYSTICAL_BIRCH_LEAVES.get(), new Item.Properties()));
	public static final Supplier<Item> MYSTICAL_BIRCH_SAPLING = REGISTRY.register("mystical_birch_sapling", () -> new BlockItem(ModBlocks.MYSTICAL_BIRCH_SAPLING.get(), new Item.Properties()));
	public static final Supplier<Item> SPOOKY_SPRUCE_LOG = REGISTRY.register("spooky_spruce_log", () -> new BlockItem(ModBlocks.SPOOKY_SPRUCE_LOG.get(), new Item.Properties()));
	public static final Supplier<Item> SPOOKY_SPRUCE_WOOD = REGISTRY.register("spooky_spruce_wood", () -> new BlockItem(ModBlocks.SPOOKY_SPRUCE_WOOD.get(), new Item.Properties()));
	public static final Supplier<Item> SPOOKY_SPRUCE_LEAVES = REGISTRY.register("spooky_spruce_leaves", () -> new BlockItem(ModBlocks.SPOOKY_SPRUCE_LEAVES.get(), new Item.Properties()));
	public static final Supplier<Item> SPOOKY_SPRUCE_SAPLING = REGISTRY.register("spooky_spruce_sapling", () -> new BlockItem(ModBlocks.SPOOKY_SPRUCE_SAPLING.get(), new Item.Properties()));
	public static final Supplier<Item> MEGABLOOM_STEM = REGISTRY.register("megabloom_stem", () -> new BlockItem(ModBlocks.MEGABLOOM_STEM.get(), new Item.Properties()));
	public static final Supplier<Item> WHITE_MEGABLOOM_PETAL = REGISTRY.register("white_megabloom_petal", () -> new BlockItem(ModBlocks.WHITE_MEGABLOOM_PETAL.get(), new Item.Properties()));
	public static final Supplier<Item> RED_MEGABLOOM_PETAL = REGISTRY.register("red_megabloom_petal", () -> new BlockItem(ModBlocks.RED_MEGABLOOM_PETAL.get(), new Item.Properties()));
	public static final Supplier<Item> YELLOW_MEGABLOOM_PETAL = REGISTRY.register("yellow_megabloom_petal", () -> new BlockItem(ModBlocks.YELLOW_MEGABLOOM_PETAL.get(), new Item.Properties()));
	public static final Supplier<Item> BLUE_MEGABLOOM_PETAL = REGISTRY.register("blue_megabloom_petal", () -> new BlockItem(ModBlocks.BLUE_MEGABLOOM_PETAL.get(), new Item.Properties()));
	public static final Supplier<Item> MAGENTA_MEGABLOOM_PETAL = REGISTRY.register("magenta_megabloom_petal", () -> new BlockItem(ModBlocks.MAGENTA_MEGABLOOM_PETAL.get(), new Item.Properties()));
	public static final Supplier<Item> CURLY_GRASS = REGISTRY.register("curly_grass", () -> new BlockItem(ModBlocks.CURLY_GRASS.get(), new Item.Properties()));
	public static final Supplier<Item> TALL_CURLY_GRASS = REGISTRY.register("tall_curly_grass", () -> new DoubleHighBlockItem(ModBlocks.TALL_CURLY_GRASS.get(), new Item.Properties()));
	public static final Supplier<Item> TWISTING_DEAD_BUSH = REGISTRY.register("twisting_dead_bush", () -> new DoubleHighBlockItem(ModBlocks.TWISTING_DEAD_BUSH.get(), new Item.Properties()));
	public static final Supplier<Item> SPELLFLOWER = REGISTRY.register("spellflower", () -> new BlockItem(ModBlocks.SPELLFLOWER.get(), new Item.Properties()));
	public static final Supplier<Item> SOUL_LYCORIS = REGISTRY.register("soul_lycoris", () -> new BlockItem(ModBlocks.SOUL_LYCORIS.get(), new Item.Properties()));
	public static final Supplier<Item> GRIM_IRIS = REGISTRY.register("grim_iris", () -> new DoubleHighBlockItem(ModBlocks.GRIM_IRIS.get(), new Item.Properties()));
	public static final Supplier<Item> RAINBOW_PETALS = REGISTRY.register("rainbow_petals", () -> new BlockItem(ModBlocks.RAINBOW_PETALS.get(), new Item.Properties()));
	public static final Supplier<Item> LIME_GLOWCAP_STEM = REGISTRY.register("lime_glowcap_stem", () -> new BlockItem(ModBlocks.LIME_GLOWCAP_STEM.get(), new Item.Properties()));
	public static final Supplier<Item> LIME_GLOWCAP_BLOCK = REGISTRY.register("lime_glowcap_block", () -> new BlockItem(ModBlocks.LIME_GLOWCAP_BLOCK.get(), new Item.Properties()));
	public static final Supplier<Item> LIME_GLOWCAP = REGISTRY.register("lime_glowcap", () -> new BlockItem(ModBlocks.LIME_GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> TALL_LIME_GLOWCAP = REGISTRY.register("tall_lime_glowcap", () -> new DoubleHighBlockItem(ModBlocks.TALL_LIME_GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> SKYBLUE_GLOWCAP_STEM = REGISTRY.register("skyblue_glowcap_stem", () -> new BlockItem(ModBlocks.SKYBLUE_GLOWCAP_STEM.get(), new Item.Properties()));
	public static final Supplier<Item> SKYBLUE_GLOWCAP_BLOCK = REGISTRY.register("skyblue_glowcap_block", () -> new BlockItem(ModBlocks.SKYBLUE_GLOWCAP_BLOCK.get(), new Item.Properties()));
	public static final Supplier<Item> SKYBLUE_GLOWCAP = REGISTRY.register("skyblue_glowcap", () -> new BlockItem(ModBlocks.SKYBLUE_GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> TALL_SKYBLUE_GLOWCAP = REGISTRY.register("tall_skyblue_glowcap", () -> new DoubleHighBlockItem(ModBlocks.TALL_SKYBLUE_GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> PINK_GLOWCAP_STEM = REGISTRY.register("pink_glowcap_stem", () -> new BlockItem(ModBlocks.PINK_GLOWCAP_STEM.get(), new Item.Properties()));
	public static final Supplier<Item> PINK_GLOWCAP_BLOCK = REGISTRY.register("pink_glowcap_block", () -> new BlockItem(ModBlocks.PINK_GLOWCAP_BLOCK.get(), new Item.Properties()));
	public static final Supplier<Item> PINK_GLOWCAP = REGISTRY.register("pink_glowcap", () -> new BlockItem(ModBlocks.PINK_GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> TALL_PINK_GLOWCAP = REGISTRY.register("tall_pink_glowcap", () -> new DoubleHighBlockItem(ModBlocks.TALL_PINK_GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> GHOST_LICHEN = REGISTRY.register("ghost_lichen", () -> new BlockItem(ModBlocks.GHOST_LICHEN.get(), new Item.Properties()));
	public static final Supplier<Item> STARING_LICHEN = REGISTRY.register("staring_lichen", () -> new BlockItem(ModBlocks.STARING_LICHEN.get(), new Item.Properties()));
	public static final Supplier<Item> BASALTIC_FUMAROLE = REGISTRY.register("basaltic_fumarole", () -> new BlockItem(ModBlocks.BASALTIC_FUMAROLE.get(), new Item.Properties()));

	public static final Supplier<Item> MEGABLOOMING_FERTILIZER = REGISTRY.register("megablooming_fertilizer", () -> new MegabloomingFertilizerItem(new Item.Properties()));

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}

	public static DeferredRegister<Item> getItemRegistry()
	{
		return REGISTRY;
	}
}