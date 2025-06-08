package com.github.mechalopa.strangebiomez.registry;

import java.util.function.Supplier;

import com.github.mechalopa.strangebiomez.StrangeBiomez;
import com.github.mechalopa.strangebiomez.world.level.block.CurlyGrassBlock;
import com.github.mechalopa.strangebiomez.world.level.block.GlowcapBlock;
import com.github.mechalopa.strangebiomez.world.level.block.MegabloomPetalBlock;
import com.github.mechalopa.strangebiomez.world.level.block.MegabloomStemBlock;
import com.github.mechalopa.strangebiomez.world.level.block.MinersBaneBlock;
import com.github.mechalopa.strangebiomez.world.level.block.ModDoublePlantBlock;
import com.github.mechalopa.strangebiomez.world.level.block.ModFlowerPotBlock;
import com.github.mechalopa.strangebiomez.world.level.block.ModLeavesBlock;
import com.github.mechalopa.strangebiomez.world.level.block.ModLichenBlock;
import com.github.mechalopa.strangebiomez.world.level.block.ModSaplingBlock;
import com.github.mechalopa.strangebiomez.world.level.block.SilverSproutsBlock;
import com.github.mechalopa.strangebiomez.world.level.block.SoulLycorisBlock;
import com.github.mechalopa.strangebiomez.world.level.block.TallMushroomBlock;
import com.github.mechalopa.strangebiomez.world.level.block.TwistingDeadBushBlock;
import com.github.mechalopa.strangebiomez.world.level.block.grower.ModTreeGrower;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks
{
	private static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(Registries.BLOCK, StrangeBiomez.MODID);

	public static final Supplier<Block> CYANIC_BIRCH_LEAVES = REGISTRY.register("cyanic_birch_leaves", () -> new ModLeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).sound(SoundType.GRASS)));
	public static final Supplier<Block> CYANIC_BIRCH_SAPLING = REGISTRY.register("cyanic_birch_sapling", () -> new ModSaplingBlock(ModTreeGrower.CYANIC_BIRCH));
	public static final Supplier<Block> HAUNTED_SPRUCE_LEAVES = REGISTRY.register("haunted_spruce_leaves", () -> new ModLeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).sound(SoundType.GRASS)));
	public static final Supplier<Block> HAUNTED_SPRUCE_SAPLING = REGISTRY.register("haunted_spruce_sapling", () -> new ModSaplingBlock(ModTreeGrower.HAUNTED_SPRUCE));
	public static final Supplier<Block> MEGABLOOM_STEM = REGISTRY.register("megabloom_stem", () -> new MegabloomStemBlock(BlockBehaviour.Properties.of().mapColor(p -> p.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? MapColor.COLOR_LIGHT_GREEN : MapColor.PLANT)));
	public static final Supplier<Block> WHITE_MEGABLOOM_PETAL = REGISTRY.register("white_megabloom_petal", () -> new MegabloomPetalBlock(BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ)));
	public static final Supplier<Block> RED_MEGABLOOM_PETAL = REGISTRY.register("red_megabloom_petal", () -> new MegabloomPetalBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED)));
	public static final Supplier<Block> YELLOW_MEGABLOOM_PETAL = REGISTRY.register("yellow_megabloom_petal", () -> new MegabloomPetalBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW)));
	public static final Supplier<Block> BLUE_MEGABLOOM_PETAL = REGISTRY.register("blue_megabloom_petal", () -> new MegabloomPetalBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE)));
	public static final Supplier<Block> MAGENTA_MEGABLOOM_PETAL = REGISTRY.register("magenta_megabloom_petal", () -> new MegabloomPetalBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA)));
	public static final Supplier<Block> CURLY_GRASS = REGISTRY.register("curly_grass", () -> new CurlyGrassBlock());
	public static final Supplier<Block> TALL_CURLY_GRASS = REGISTRY.register("tall_curly_grass", () -> new ModDoublePlantBlock());
	public static final Supplier<Block> TWISTING_DEAD_BUSH = REGISTRY.register("twisting_dead_bush", () -> new TwistingDeadBushBlock());
	public static final Supplier<Block> SILVER_SPROUTS = REGISTRY.register("silver_sprouts", () -> new SilverSproutsBlock());
	public static final Supplier<Block> SOUL_LYCORIS = REGISTRY.register("soul_lycoris", () -> new SoulLycorisBlock(MobEffects.INVISIBILITY, 8.0F));
	public static final Supplier<Block> MINERS_BANE = REGISTRY.register("miners_bane", () -> new MinersBaneBlock(MobEffects.DIG_SLOWDOWN, 12.0F));
	public static final Supplier<Block> GLOWCAP = REGISTRY.register("glowcap", () -> new GlowcapBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).lightLevel(p -> 10)));
	public static final Supplier<Block> TALL_GLOWCAP = REGISTRY.register("tall_glowcap", () -> new TallMushroomBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).lightLevel(p -> 10)));
	public static final Supplier<Block> SPIRITUAL_GLOWCAP = REGISTRY.register("spiritual_glowcap", () -> new GlowcapBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).lightLevel(p -> 10)));
	public static final Supplier<Block> TALL_SPIRITUAL_GLOWCAP = REGISTRY.register("tall_spiritual_glowcap", () -> new TallMushroomBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).lightLevel(p -> 10)));
	public static final Supplier<Block> MAGICAL_GLOWCAP = REGISTRY.register("magical_glowcap", () -> new GlowcapBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA).lightLevel(p -> 10)));
	public static final Supplier<Block> TALL_MAGICAL_GLOWCAP = REGISTRY.register("tall_magical_glowcap", () -> new TallMushroomBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA).lightLevel(p -> 10)));
	public static final Supplier<Block> GHOST_LICHEN = REGISTRY.register("ghost_lichen", () -> new ModLichenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).sound(SoundType.ROOTS).lightLevel(ModLichenBlock.emission(7))));
	public static final Supplier<Block> STARING_LICHEN = REGISTRY.register("staring_lichen", () -> new ModLichenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).sound(SoundType.ROOTS).lightLevel(ModLichenBlock.emission(7))));
	public static final Supplier<Block> POTTED_MYSTICAL_BIRCH_SAPLING = REGISTRY.register("potted_mystical_birch_sapling", () -> new ModFlowerPotBlock(CYANIC_BIRCH_SAPLING.get()));
	public static final Supplier<Block> POTTED_SPOOKY_SPRUCE_SAPLING = REGISTRY.register("potted_spooky_spruce_sapling", () -> new ModFlowerPotBlock(HAUNTED_SPRUCE_SAPLING.get()));
	public static final Supplier<Block> POTTED_SOUL_LYCORIS = REGISTRY.register("potted_soul_lycoris", () -> new ModFlowerPotBlock(SOUL_LYCORIS.get()));
	public static final Supplier<Block> POTTED_MINERS_BANE = REGISTRY.register("potted_miners_bane", () -> new ModFlowerPotBlock(MINERS_BANE.get()));
	public static final Supplier<Block> POTTED_GLOWCAP = REGISTRY.register("potted_glowcap", () -> new ModFlowerPotBlock(GLOWCAP.get()));
	public static final Supplier<Block> POTTED_SPIRITUAL_GLOWCAP = REGISTRY.register("potted_spiritual_glowcap", () -> new ModFlowerPotBlock(SPIRITUAL_GLOWCAP.get()));
	public static final Supplier<Block> POTTED_MAGICAL_GLOWCAP = REGISTRY.register("potted_magical_glowcap", () -> new ModFlowerPotBlock(MAGICAL_GLOWCAP.get()));

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}