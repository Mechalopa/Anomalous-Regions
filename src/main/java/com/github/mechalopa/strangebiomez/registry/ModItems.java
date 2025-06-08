package com.github.mechalopa.strangebiomez.registry;

import java.util.function.Supplier;

import com.github.mechalopa.strangebiomez.StrangeBiomez;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems
{
	private static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(Registries.ITEM, StrangeBiomez.MODID);

	public static final Supplier<Item> CYANIC_BIRCH_LEAVES = REGISTRY.register("cyanic_birch_leaves", () -> new BlockItem(ModBlocks.CYANIC_BIRCH_LEAVES.get(), new Item.Properties()));
	public static final Supplier<Item> CYANIC_BIRCH_SAPLING = REGISTRY.register("cyanic_birch_sapling", () -> new BlockItem(ModBlocks.CYANIC_BIRCH_SAPLING.get(), new Item.Properties()));
	public static final Supplier<Item> HAUNTED_SPRUCE_LEAVES = REGISTRY.register("haunted_spruce_leaves", () -> new BlockItem(ModBlocks.HAUNTED_SPRUCE_LEAVES.get(), new Item.Properties()));
	public static final Supplier<Item> HAUNTED_SPRUCE_SAPLING = REGISTRY.register("haunted_spruce_sapling", () -> new BlockItem(ModBlocks.HAUNTED_SPRUCE_SAPLING.get(), new Item.Properties()));
	public static final Supplier<Item> MEGABLOOM_STEM = REGISTRY.register("megabloom_stem", () -> new BlockItem(ModBlocks.MEGABLOOM_STEM.get(), new Item.Properties()));
	public static final Supplier<Item> WHITE_MEGABLOOM_PETAL = REGISTRY.register("white_megabloom_petal", () -> new BlockItem(ModBlocks.WHITE_MEGABLOOM_PETAL.get(), new Item.Properties()));
	public static final Supplier<Item> RED_MEGABLOOM_PETAL = REGISTRY.register("red_megabloom_petal", () -> new BlockItem(ModBlocks.RED_MEGABLOOM_PETAL.get(), new Item.Properties()));
	public static final Supplier<Item> YELLOW_MEGABLOOM_PETAL = REGISTRY.register("yellow_megabloom_petal", () -> new BlockItem(ModBlocks.YELLOW_MEGABLOOM_PETAL.get(), new Item.Properties()));
	public static final Supplier<Item> BLUE_MEGABLOOM_PETAL = REGISTRY.register("blue_megabloom_petal", () -> new BlockItem(ModBlocks.BLUE_MEGABLOOM_PETAL.get(), new Item.Properties()));
	public static final Supplier<Item> MAGENTA_MEGABLOOM_PETAL = REGISTRY.register("magenta_megabloom_petal", () -> new BlockItem(ModBlocks.MAGENTA_MEGABLOOM_PETAL.get(), new Item.Properties()));
	public static final Supplier<Item> CURLY_GRASS = REGISTRY.register("curly_grass", () -> new BlockItem(ModBlocks.CURLY_GRASS.get(), new Item.Properties()));
	public static final Supplier<Item> TALL_CURLY_GRASS = REGISTRY.register("tall_curly_grass", () -> new DoubleHighBlockItem(ModBlocks.TALL_CURLY_GRASS.get(), new Item.Properties()));
	public static final Supplier<Item> TWISTING_DEAD_BUSH = REGISTRY.register("twisting_dead_bush", () -> new DoubleHighBlockItem(ModBlocks.TWISTING_DEAD_BUSH.get(), new Item.Properties()));
	public static final Supplier<Item> SILVER_SPROUTS = REGISTRY.register("silver_sprouts", () -> new BlockItem(ModBlocks.SILVER_SPROUTS.get(), new Item.Properties()));
	public static final Supplier<Item> SOUL_LYCORIS = REGISTRY.register("soul_lycoris", () -> new BlockItem(ModBlocks.SOUL_LYCORIS.get(), new Item.Properties()));
	public static final Supplier<Item> MINERS_BANE = REGISTRY.register("miners_bane", () -> new BlockItem(ModBlocks.MINERS_BANE.get(), new Item.Properties()));
	public static final Supplier<Item> GLOWCAP = REGISTRY.register("glowcap", () -> new BlockItem(ModBlocks.GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> TALL_GLOWCAP = REGISTRY.register("tall_glowcap", () -> new DoubleHighBlockItem(ModBlocks.TALL_GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> SPIRITUAL_GLOWCAP = REGISTRY.register("spiritual_glowcap", () -> new BlockItem(ModBlocks.SPIRITUAL_GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> TALL_SPIRITUAL_GLOWCAP = REGISTRY.register("tall_spiritual_glowcap", () -> new DoubleHighBlockItem(ModBlocks.TALL_SPIRITUAL_GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> MAGICAL_GLOWCAP = REGISTRY.register("magical_glowcap", () -> new BlockItem(ModBlocks.MAGICAL_GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> TALL_MAGICAL_GLOWCAP = REGISTRY.register("tall_magical_glowcap", () -> new DoubleHighBlockItem(ModBlocks.TALL_MAGICAL_GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> GHOST_LICHEN = REGISTRY.register("ghost_lichen", () -> new BlockItem(ModBlocks.GHOST_LICHEN.get(), new Item.Properties()));
	public static final Supplier<Item> STARING_LICHEN = REGISTRY.register("staring_lichen", () -> new BlockItem(ModBlocks.STARING_LICHEN.get(), new Item.Properties()));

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