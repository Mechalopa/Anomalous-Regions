package com.github.mechalopa.strangebiomez.registry;

import java.util.function.Supplier;

import com.github.mechalopa.strangebiomez.StrangeBiomez;
import com.github.mechalopa.strangebiomez.world.level.block.CurlyGrassBlock;
import com.github.mechalopa.strangebiomez.world.level.block.DenseInfestedBlock;
import com.github.mechalopa.strangebiomez.world.level.block.GlowcapBlock;
import com.github.mechalopa.strangebiomez.world.level.block.MinersBaneBlock;
import com.github.mechalopa.strangebiomez.world.level.block.ModDoublePlantBlock;
import com.github.mechalopa.strangebiomez.world.level.block.ModFlowerPotBlock;
import com.github.mechalopa.strangebiomez.world.level.block.ModLeavesBlock;
import com.github.mechalopa.strangebiomez.world.level.block.ModLichenBlock;
import com.github.mechalopa.strangebiomez.world.level.block.ModSaplingBlock;
import com.github.mechalopa.strangebiomez.world.level.block.SilverSproutsBlock;
import com.github.mechalopa.strangebiomez.world.level.block.TallMushroomBlock;
import com.github.mechalopa.strangebiomez.world.level.block.TwistingDeadBushBlock;
import com.github.mechalopa.strangebiomez.world.level.block.grower.ModTreeGrower;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks
{
	private static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(Registries.BLOCK, StrangeBiomez.MODID);

	public static final Supplier<Block> CYANIC_BIRCH_LEAVES = REGISTRY.register("cyanic_birch_leaves", () -> new ModLeavesBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).sound(SoundType.GRASS)));
	public static final Supplier<Block> CYANIC_BIRCH_SAPLING = REGISTRY.register("cyanic_birch_sapling", () -> new ModSaplingBlock(ModTreeGrower.CYANIC_BIRCH));
	public static final Supplier<Block> CURLY_GRASS = REGISTRY.register("curly_grass", () -> new CurlyGrassBlock());
	public static final Supplier<Block> TALL_CURLY_GRASS = REGISTRY.register("tall_curly_grass", () -> new ModDoublePlantBlock());
	public static final Supplier<Block> TWISTING_DEAD_BUSH = REGISTRY.register("twisting_dead_bush", () -> new TwistingDeadBushBlock());
	public static final Supplier<Block> SILVER_SPROUTS = REGISTRY.register("silver_sprouts", () -> new SilverSproutsBlock());
	public static final Supplier<Block> MINERS_BANE = REGISTRY.register("miners_bane", () -> new MinersBaneBlock(MobEffects.DIG_SLOWDOWN, 12.0F));
	public static final Supplier<Block> GLOWCAP = REGISTRY.register("glowcap", () -> new GlowcapBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).lightLevel(p -> 7)));
	public static final Supplier<Block> TALL_GLOWCAP = REGISTRY.register("tall_glowcap", () -> new TallMushroomBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).lightLevel(p -> 7)));
	public static final Supplier<Block> MAGICAL_GLOWCAP = REGISTRY.register("magical_glowcap", () -> new GlowcapBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA).lightLevel(p -> 7)));
	public static final Supplier<Block> TALL_MAGICAL_GLOWCAP = REGISTRY.register("tall_magical_glowcap", () -> new TallMushroomBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA).lightLevel(p -> 7)));
	public static final Supplier<Block> STARING_LICHEN = REGISTRY.register("staring_lichen", () -> new ModLichenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).sound(SoundType.ROOTS).lightLevel(ModLichenBlock.emission(7))));
	public static final Supplier<Block> DENSE_INFESTED_COBBLESTONE_DUMMY_HOST = REGISTRY.register("dense_infested_cobblestone_dummy_host", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
	public static final Supplier<Block> DENSE_INFESTED_COBBLESTONE = REGISTRY.register("dense_infested_cobblestone", () -> new DenseInfestedBlock(ModBlocks.DENSE_INFESTED_COBBLESTONE_DUMMY_HOST.get(), Blocks.INFESTED_COBBLESTONE, BlockBehaviour.Properties.of().mapColor(MapColor.CLAY)));
	public static final Supplier<Block> POTTED_MINERS_BANE = REGISTRY.register("potted_miners_bane", () -> new ModFlowerPotBlock(MINERS_BANE.get()));
	public static final Supplier<Block> POTTED_GLOWCAP = REGISTRY.register("potted_glowcap", () -> new ModFlowerPotBlock(GLOWCAP.get()));
	public static final Supplier<Block> POTTED_MAGICAL_GLOWCAP = REGISTRY.register("potted_magical_glowcap", () -> new ModFlowerPotBlock(MAGICAL_GLOWCAP.get()));

	@SubscribeEvent
	public static void register(IEventBus eventBus)
	{
		REGISTRY.register(eventBus);
	}
}