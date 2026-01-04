package com.github.mechalopa.regionesanomalae.registry;

import java.util.function.Supplier;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.github.mechalopa.regionesanomalae.util.ModUtils;
import com.github.mechalopa.regionesanomalae.world.level.block.BubblebudBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.BuriedBoneBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.FumaroleBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.GhostlyArumBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.GlowcapBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.GlowcapCapBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.GlowcapStemBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.GoodCactusBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.GoodLupineBlock;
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
import com.github.mechalopa.regionesanomalae.world.level.block.ModTallGrassBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.SoulLycorisBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.SpellflowerBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.TallDeadBushBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.TallGlowcapBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.UmbrafflesiaBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.UmbralLeavesBlock;
import com.github.mechalopa.regionesanomalae.world.level.block.grower.ModTreeGrower;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Block;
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

	public static final Supplier<Block> MYSTICAL_BIRCH_LEAVES = REGISTRY.register("mystical_birch_leaves", () -> ModLeavesBlock.create(MapColor.COLOR_CYAN, SoundType.GRASS));
	public static final Supplier<Block> MYSTICAL_BIRCH_SAPLING = REGISTRY.register("mystical_birch_sapling", () -> ModSaplingBlock.create(ModTreeGrower.MYSTICAL_BIRCH));
	public static final Supplier<Block> SPOOKY_SPRUCE_LOG = REGISTRY.register("spooky_spruce_log", () -> ModLogBlock.create(MapColor.PODZOL, MapColor.COLOR_BROWN));
	public static final Supplier<Block> SPOOKY_SPRUCE_WOOD = REGISTRY.register("spooky_spruce_wood", () -> ModLogBlock.createWood(MapColor.PODZOL));
	public static final Supplier<Block> SPOOKY_SPRUCE_LEAVES = REGISTRY.register("spooky_spruce_leaves", () -> ModLeavesBlock.create(MapColor.COLOR_BROWN, SoundType.GRASS));
	public static final Supplier<Block> SPOOKY_SPRUCE_SAPLING = REGISTRY.register("spooky_spruce_sapling", () -> ModSaplingBlock.create(ModTreeGrower.SPOOKY_SPRUCE));
	public static final Supplier<Block> UMBRAL_LEAVES = REGISTRY.register("umbral_leaves", () -> UmbralLeavesBlock.create(MapColor.COLOR_GREEN, SoundType.GRASS));
	public static final Supplier<Block> UMBRAL_TREE_SAPLING = REGISTRY.register("umbral_tree_sapling", () -> ModSaplingBlock.create(ModTreeGrower.UMBRAL_TREE));
	public static final Supplier<Block> MEGABLOOM_STEM = REGISTRY.register("megabloom_stem", () -> MegabloomStemBlock.create(MapColor.COLOR_LIGHT_GREEN, MapColor.PLANT));
	public static final Supplier<Block> WHITE_MEGABLOOM_PETAL = REGISTRY.register("white_megabloom_petal", () -> MegabloomPetalBlock.create(MapColor.QUARTZ));
	public static final Supplier<Block> RED_MEGABLOOM_PETAL = REGISTRY.register("red_megabloom_petal", () -> MegabloomPetalBlock.create(MapColor.COLOR_RED));
	public static final Supplier<Block> ORANGE_MEGABLOOM_PETAL = REGISTRY.register("orange_megabloom_petal", () -> MegabloomPetalBlock.create(MapColor.COLOR_ORANGE));
	public static final Supplier<Block> YELLOW_MEGABLOOM_PETAL = REGISTRY.register("yellow_megabloom_petal", () -> MegabloomPetalBlock.create(MapColor.COLOR_YELLOW));
	public static final Supplier<Block> BLUE_MEGABLOOM_PETAL = REGISTRY.register("blue_megabloom_petal", () -> MegabloomPetalBlock.create(MapColor.COLOR_BLUE));
	public static final Supplier<Block> MAGENTA_MEGABLOOM_PETAL = REGISTRY.register("magenta_megabloom_petal", () -> MegabloomPetalBlock.create(MapColor.COLOR_MAGENTA));
	public static final Supplier<Block> PINK_MEGABLOOM_PETAL = REGISTRY.register("pink_megabloom_petal", () -> MegabloomPetalBlock.create(MapColor.COLOR_PINK));
	public static final Supplier<Block> CURLY_GRASS = REGISTRY.register("curly_grass", () -> ModTallGrassBlock.create());
	public static final Supplier<Block> TALL_CURLY_GRASS = REGISTRY.register("tall_curly_grass", () -> ModDoublePlantBlock.createGrass());
	public static final Supplier<Block> SHORT_GLITTER_GRASS = REGISTRY.register("short_glitter_grass", () -> ModTallGrassBlock.create());
	public static final Supplier<Block> TALL_GLITTER_GRASS = REGISTRY.register("tall_glitter_grass", () -> ModDoublePlantBlock.createGrass());
	public static final Supplier<Block> SCARY_DEAD_BUSH = REGISTRY.register("scary_dead_bush", () -> TallDeadBushBlock.create());
	public static final Supplier<Block> TWISTING_DEAD_BUSH = REGISTRY.register("twisting_dead_bush", () -> TallDeadBushBlock.create());
	public static final Supplier<Block> SPELLFLOWER = REGISTRY.register("spellflower", () -> new SpellflowerBlock(MobEffects.REGENERATION, 8.0F));
	public static final Supplier<Block> BUBBLEBUD = REGISTRY.register("bubblebud", () -> new BubblebudBlock(MobEffects.LEVITATION, 9.0F));
	public static final Supplier<Block> GHOSTLY_ARUM = REGISTRY.register("ghostly_arum", () -> new GhostlyArumBlock(MobEffects.INVISIBILITY, 8.0F));
	public static final Supplier<Block> SOUL_LYCORIS = REGISTRY.register("soul_lycoris", () -> new SoulLycorisBlock(MobEffects.INVISIBILITY, 8.0F));
	public static final Supplier<Block> GOOD_LUPINE = REGISTRY.register("good_lupine", () -> new GoodLupineBlock());
	public static final Supplier<Block> GRIM_IRIS = REGISTRY.register("grim_iris", () -> new GrimIrisBlock());
	public static final Supplier<Block> RAINBOW_PETALS = REGISTRY.register("rainbow_petals", () -> ModFlowerBedBlock.create());
	public static final Supplier<Block> UMBRAFFLESIA = REGISTRY.register("umbrafflesia", () -> UmbrafflesiaBlock.create());
	public static final Supplier<Block> GOOD_CACTUS = REGISTRY.register("good_cactus", () -> GoodCactusBlock.create());
	public static final Supplier<Block> LIME_GLOWCAP_STEM = REGISTRY.register("lime_glowcap_stem", () -> GlowcapStemBlock.create(MapColor.COLOR_LIGHT_GREEN));
	public static final Supplier<Block> LIME_GLOWCAP_BLOCK = REGISTRY.register("lime_glowcap_block", () -> GlowcapCapBlock.create(MapColor.COLOR_LIGHT_GREEN));
	public static final Supplier<Block> LIME_GLOWCAP = REGISTRY.register("lime_glowcap", () -> GlowcapBlock.create(MapColor.COLOR_LIGHT_GREEN));
	public static final Supplier<Block> TALL_LIME_GLOWCAP = REGISTRY.register("tall_lime_glowcap", () -> TallGlowcapBlock.create(ModConfiguredFeatures.HUGE_LIME_GLOWCAP_PLANTED, MapColor.COLOR_LIGHT_GREEN));
	public static final Supplier<Block> SKYBLUE_GLOWCAP_STEM = REGISTRY.register("skyblue_glowcap_stem", () -> GlowcapStemBlock.create(MapColor.COLOR_LIGHT_BLUE));
	public static final Supplier<Block> SKYBLUE_GLOWCAP_BLOCK = REGISTRY.register("skyblue_glowcap_block", () -> GlowcapCapBlock.create(MapColor.COLOR_LIGHT_BLUE));
	public static final Supplier<Block> SKYBLUE_GLOWCAP = REGISTRY.register("skyblue_glowcap", () -> GlowcapBlock.create(MapColor.COLOR_LIGHT_BLUE));
	public static final Supplier<Block> TALL_SKYBLUE_GLOWCAP = REGISTRY.register("tall_skyblue_glowcap", () -> TallGlowcapBlock.create(ModConfiguredFeatures.HUGE_SKYBLUE_GLOWCAP_PLANTED, MapColor.COLOR_LIGHT_BLUE));
	public static final Supplier<Block> PINK_GLOWCAP_STEM = REGISTRY.register("pink_glowcap_stem", () -> GlowcapStemBlock.create(MapColor.COLOR_MAGENTA));
	public static final Supplier<Block> PINK_GLOWCAP_BLOCK = REGISTRY.register("pink_glowcap_block", () -> GlowcapCapBlock.create(MapColor.COLOR_MAGENTA));
	public static final Supplier<Block> PINK_GLOWCAP = REGISTRY.register("pink_glowcap", () -> GlowcapBlock.create(MapColor.COLOR_MAGENTA));
	public static final Supplier<Block> TALL_PINK_GLOWCAP = REGISTRY.register("tall_pink_glowcap", () -> TallGlowcapBlock.create(ModConfiguredFeatures.HUGE_PINK_GLOWCAP_PLANTED, MapColor.COLOR_MAGENTA));
	public static final Supplier<Block> GHOST_LICHEN = REGISTRY.register("ghost_lichen", () -> ModLichenBlock.create(MapColor.GLOW_LICHEN, SoundType.GLOW_LICHEN, 7));
	public static final Supplier<Block> STARING_LICHEN = REGISTRY.register("staring_lichen", () -> ModLichenBlock.create(MapColor.COLOR_PURPLE, SoundType.ROOTS, 7));
	public static final Supplier<Block> POTTED_MYSTICAL_BIRCH_SAPLING = REGISTRY.register("potted_mystical_birch_sapling", () -> ModFlowerPotBlock.create(MYSTICAL_BIRCH_SAPLING.get()));
	public static final Supplier<Block> POTTED_SPOOKY_SPRUCE_SAPLING = REGISTRY.register("potted_spooky_spruce_sapling", () -> ModFlowerPotBlock.create(SPOOKY_SPRUCE_SAPLING.get()));
	public static final Supplier<Block> POTTED_UMBRAL_TREE_SAPLING = REGISTRY.register("potted_umbral_tree_sapling", () -> ModFlowerPotBlock.create(UMBRAL_TREE_SAPLING.get()));
	public static final Supplier<Block> POTTED_SPELLFLOWER = REGISTRY.register("potted_spellflower", () -> ModFlowerPotBlock.create(SPELLFLOWER.get()));
	public static final Supplier<Block> POTTED_BUBBLEBUD = REGISTRY.register("potted_bubblebud", () -> ModFlowerPotBlock.create(BUBBLEBUD.get()));
	public static final Supplier<Block> POTTED_GHOSTLY_ARUM = REGISTRY.register("potted_ghostly_arum", () -> ModFlowerPotBlock.create(GHOSTLY_ARUM.get()));
	public static final Supplier<Block> POTTED_SOUL_LYCORIS = REGISTRY.register("potted_soul_lycoris", () -> ModFlowerPotBlock.create(SOUL_LYCORIS.get()));
	public static final Supplier<Block> POTTED_GOOD_CACTUS = REGISTRY.register("potted_good_cactus", () -> ModFlowerPotBlock.create(GOOD_CACTUS.get()));
	public static final Supplier<Block> POTTED_LIME_GLOWCAP = REGISTRY.register("potted_lime_glowcap", () -> ModFlowerPotBlock.create(LIME_GLOWCAP.get()));
	public static final Supplier<Block> POTTED_SKYBLUE_GLOWCAP = REGISTRY.register("potted_skyblue_glowcap", () -> ModFlowerPotBlock.create(SKYBLUE_GLOWCAP.get()));
	public static final Supplier<Block> POTTED_PINK_GLOWCAP = REGISTRY.register("potted_pink_glowcap", () -> ModFlowerPotBlock.create(PINK_GLOWCAP.get()));
	public static final Supplier<Block> BASALTIC_FUMAROLE = REGISTRY.register("basaltic_fumarole", () -> new FumaroleBlock(BlockBehaviour.Properties.of().mapColor(MapColor.NETHER).instrument(NoteBlockInstrument.BASEDRUM).forceSolidOn().strength(1.25F, 4.2F).lightLevel(p -> FumaroleBlock.isActive(p) ? 1 : 0).sound(SoundType.BASALT).hasPostProcess(ModUtils::always)));
	public static final Supplier<Block> BURIED_BONE = REGISTRY.register("buried_bone", () -> new BuriedBoneBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).noCollission().strength(0.1F).sound(SoundType.BONE_BLOCK).pushReaction(PushReaction.DESTROY)));

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}