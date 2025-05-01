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
	public static final Supplier<Item> CURLY_GRASS = REGISTRY.register("curly_grass", () -> new BlockItem(ModBlocks.CURLY_GRASS.get(), new Item.Properties()));
	public static final Supplier<Item> TALL_CURLY_GRASS = REGISTRY.register("tall_curly_grass", () -> new DoubleHighBlockItem(ModBlocks.TALL_CURLY_GRASS.get(), new Item.Properties()));
	public static final Supplier<Item> TWISTING_DEAD_BUSH = REGISTRY.register("twisting_dead_bush", () -> new DoubleHighBlockItem(ModBlocks.TWISTING_DEAD_BUSH.get(), new Item.Properties()));
	public static final Supplier<Item> SILVER_SPROUTS = REGISTRY.register("silver_sprouts", () -> new BlockItem(ModBlocks.SILVER_SPROUTS.get(), new Item.Properties()));
	public static final Supplier<Item> MINERS_BANE = REGISTRY.register("miners_bane", () -> new BlockItem(ModBlocks.MINERS_BANE.get(), new Item.Properties()));
	public static final Supplier<Item> GLOWCAP = REGISTRY.register("glowcap", () -> new BlockItem(ModBlocks.GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> TALL_GLOWCAP = REGISTRY.register("tall_glowcap", () -> new DoubleHighBlockItem(ModBlocks.TALL_GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> MAGICAL_GLOWCAP = REGISTRY.register("magical_glowcap", () -> new BlockItem(ModBlocks.MAGICAL_GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> TALL_MAGICAL_GLOWCAP = REGISTRY.register("tall_magical_glowcap", () -> new DoubleHighBlockItem(ModBlocks.TALL_MAGICAL_GLOWCAP.get(), new Item.Properties()));
	public static final Supplier<Item> STARING_LICHEN = REGISTRY.register("staring_lichen", () -> new BlockItem(ModBlocks.STARING_LICHEN.get(), new Item.Properties()));
	public static final Supplier<Item> DENSE_INFESTED_COBBLESTONE = REGISTRY.register("dense_infested_cobblestone", () -> new BlockItem(ModBlocks.DENSE_INFESTED_COBBLESTONE.get(), new Item.Properties()));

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