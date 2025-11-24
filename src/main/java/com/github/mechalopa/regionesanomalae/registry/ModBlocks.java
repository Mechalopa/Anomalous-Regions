package com.github.mechalopa.regionesanomalae.registry;

import java.util.function.Supplier;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.github.mechalopa.regionesanomalae.world.level.block.BuriedBoneBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.CurlyGrassBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.FumaroleBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.GlowcapBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.GlowcapCapBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.GlowcapStemBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.GrimIrisBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.MegabloomPetalBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.MegabloomStemBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.ModDoublePlantBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.ModFlowerBedBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.ModFlowerPotBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.ModLeavesBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.ModLichenBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.ModLogBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.ModSaplingBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.SoulLycorisBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.SpellflowerBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.TallGlowcapBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.TwistingDeadBushBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.grower.ModTreeGrower;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks
{
	private static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(Registries.BLOCK, RegionesAnomalae.MODID);

	public static final Supplier<Block> MYSTICAL_BIRCH_LEAVES = REGISTRY.register("mystical_birch_leaves", () -> new ModLeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).sound(SoundType.GRASS)));
	public static final Supplier<Block> MYSTICAL_BIRCH_SAPLING = REGISTRY.register("mystical_birch_sapling", () -> new ModSaplingBlock(ModTreeGrower.MYSTICAL_BIRCH));
	public static final Supplier<Block> SPOOKY_SPRUCE_LOG = REGISTRY.register("spooky_spruce_log", () -> ModLogBlock.log(MapColor.PODZOL, MapColor.COLOR_BROWN));
	public static final Supplier<Block> SPOOKY_SPRUCE_WOOD = REGISTRY.register("spooky_spruce_wood", () -> ModLogBlock.wood(MapColor.PODZOL));
	public static final Supplier<Block> SPOOKY_SPRUCE_LEAVES = REGISTRY.register("spooky_spruce_leaves", () -> new ModLeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).sound(SoundType.GRASS)));
	public static final Supplier<Block> SPOOKY_SPRUCE_SAPLING = REGISTRY.register("spooky_spruce_sapling", () -> new ModSaplingBlock(ModTreeGrower.SPOOKY_SPRUCE));
	public static final Supplier<Block> MEGABLOOM_STEM = REGISTRY.register("megabloom_stem", () -> new MegabloomStemBlock(BlockBehaviour.Properties.of().mapColor(p -> p.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? MapColor.COLOR_LIGHT_GREEN : MapColor.PLANT)));
	public static final Supplier<Block> WHITE_MEGABLOOM_PETAL = REGISTRY.register("white_megabloom_petal", () -> new MegabloomPetalBlock(BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ)));
	public static final Supplier<Block> RED_MEGABLOOM_PETAL = REGISTRY.register("red_megabloom_petal", () -> new MegabloomPetalBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED)));
	public static final Supplier<Block> YELLOW_MEGABLOOM_PETAL = REGISTRY.register("yellow_megabloom_petal", () -> new MegabloomPetalBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW)));
	public static final Supplier<Block> BLUE_MEGABLOOM_PETAL = REGISTRY.register("blue_megabloom_petal", () -> new MegabloomPetalBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE)));
	public static final Supplier<Block> MAGENTA_MEGABLOOM_PETAL = REGISTRY.register("magenta_megabloom_petal", () -> new MegabloomPetalBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA)));
	public static final Supplier<Block> CURLY_GRASS = REGISTRY.register("curly_grass", () -> new CurlyGrassBlock());
	public static final Supplier<Block> TALL_CURLY_GRASS = REGISTRY.register("tall_curly_grass", () -> new ModDoublePlantBlock());
	public static final Supplier<Block> TWISTING_DEAD_BUSH = REGISTRY.register("twisting_dead_bush", () -> new TwistingDeadBushBlock());
	public static final Supplier<Block> SPELLFLOWER = REGISTRY.register("spellflower", () -> new SpellflowerBlock(MobEffects.REGENERATION, 8.0F));
	public static final Supplier<Block> SOUL_LYCORIS = REGISTRY.register("soul_lycoris", () -> new SoulLycorisBlock(MobEffects.INVISIBILITY, 8.0F));
	public static final Supplier<Block> GRIM_IRIS = REGISTRY.register("grim_iris", () -> new GrimIrisBlock());
	public static final Supplier<Block> RAINBOW_PETALS = REGISTRY.register("rainbow_petals", () -> new ModFlowerBedBlock());
	public static final Supplier<Block> LIME_GLOWCAP_STEM = REGISTRY.register("lime_glowcap_stem", () -> new GlowcapStemBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GREEN).lightLevel(p -> 10)));
	public static final Supplier<Block> LIME_GLOWCAP_BLOCK = REGISTRY.register("lime_glowcap_block", () -> new GlowcapCapBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GREEN).lightLevel(p -> 10)));
	public static final Supplier<Block> LIME_GLOWCAP = REGISTRY.register("lime_glowcap", () -> new GlowcapBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GREEN).lightLevel(p -> 7)));
	public static final Supplier<Block> TALL_LIME_GLOWCAP = REGISTRY.register("tall_lime_glowcap", () -> new TallGlowcapBlock(ModConfiguredFeatures.HUGE_LIME_GLOWCAP_PLANTED, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GREEN).lightLevel(p -> 7)));
	public static final Supplier<Block> SKYBLUE_GLOWCAP_STEM = REGISTRY.register("skyblue_glowcap_stem", () -> new GlowcapStemBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).lightLevel(p -> 10)));
	public static final Supplier<Block> SKYBLUE_GLOWCAP_BLOCK = REGISTRY.register("skyblue_glowcap_block", () -> new GlowcapCapBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).lightLevel(p -> 10)));
	public static final Supplier<Block> SKYBLUE_GLOWCAP = REGISTRY.register("skyblue_glowcap", () -> new GlowcapBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).lightLevel(p -> 7)));
	public static final Supplier<Block> TALL_SKYBLUE_GLOWCAP = REGISTRY.register("tall_skyblue_glowcap", () -> new TallGlowcapBlock(ModConfiguredFeatures.HUGE_SKYBLUE_GLOWCAP_PLANTED, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).lightLevel(p -> 7)));
	public static final Supplier<Block> PINK_GLOWCAP_STEM = REGISTRY.register("pink_glowcap_stem", () -> new GlowcapStemBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA).lightLevel(p -> 10)));
	public static final Supplier<Block> PINK_GLOWCAP_BLOCK = REGISTRY.register("pink_glowcap_block", () -> new GlowcapCapBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA).lightLevel(p -> 10)));
	public static final Supplier<Block> PINK_GLOWCAP = REGISTRY.register("pink_glowcap", () -> new GlowcapBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA).lightLevel(p -> 7)));
	public static final Supplier<Block> TALL_PINK_GLOWCAP = REGISTRY.register("tall_pink_glowcap", () -> new TallGlowcapBlock(ModConfiguredFeatures.HUGE_PINK_GLOWCAP_PLANTED, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA).lightLevel(p -> 7)));
	public static final Supplier<Block> GHOST_LICHEN = REGISTRY.register("ghost_lichen", () -> new ModLichenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).sound(SoundType.ROOTS).lightLevel(ModLichenBlock.emission(7))));
	public static final Supplier<Block> STARING_LICHEN = REGISTRY.register("staring_lichen", () -> new ModLichenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).sound(SoundType.ROOTS).lightLevel(ModLichenBlock.emission(7))));
	public static final Supplier<Block> POTTED_MYSTICAL_BIRCH_SAPLING = REGISTRY.register("potted_mystical_birch_sapling", () -> new ModFlowerPotBlock(MYSTICAL_BIRCH_SAPLING.get()));
	public static final Supplier<Block> POTTED_SPOOKY_SPRUCE_SAPLING = REGISTRY.register("potted_spooky_spruce_sapling", () -> new ModFlowerPotBlock(SPOOKY_SPRUCE_SAPLING.get()));
	public static final Supplier<Block> POTTED_SPELLFLOWER = REGISTRY.register("potted_spellflower", () -> new ModFlowerPotBlock(SPELLFLOWER.get()));
	public static final Supplier<Block> POTTED_SOUL_LYCORIS = REGISTRY.register("potted_soul_lycoris", () -> new ModFlowerPotBlock(SOUL_LYCORIS.get()));
	public static final Supplier<Block> POTTED_LIME_GLOWCAP = REGISTRY.register("potted_lime_glowcap", () -> new ModFlowerPotBlock(LIME_GLOWCAP.get()));
	public static final Supplier<Block> POTTED_SKYBLUE_GLOWCAP = REGISTRY.register("potted_skyblue_glowcap", () -> new ModFlowerPotBlock(SKYBLUE_GLOWCAP.get()));
	public static final Supplier<Block> POTTED_PINK_GLOWCAP = REGISTRY.register("potted_pink_glowcap", () -> new ModFlowerPotBlock(PINK_GLOWCAP.get()));
	public static final Supplier<Block> BASALTIC_FUMAROLE = REGISTRY.register("basaltic_fumarole", () -> new FumaroleBlock(BlockBehaviour.Properties.of().mapColor(MapColor.NETHER).instrument(NoteBlockInstrument.BASEDRUM).forceSolidOn().strength(1.25F, 4.2F).lightLevel(p -> FumaroleBlock.isActive(p) ? 1 : 0).sound(SoundType.BASALT).hasPostProcess((state, getter, pos) -> true)));
	public static final Supplier<Block> BURIED_BONE = REGISTRY.register("buried_bone", () -> new BuriedBoneBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).noCollission().strength(0.1F).sound(SoundType.BONE_BLOCK).pushReaction(PushReaction.DESTROY)));

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}