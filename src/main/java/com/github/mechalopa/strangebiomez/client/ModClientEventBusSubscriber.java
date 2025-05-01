package com.github.mechalopa.strangebiomez.client;

import com.github.mechalopa.strangebiomez.StrangeBiomez;
import com.github.mechalopa.strangebiomez.registry.ModBlocks;

import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

@EventBusSubscriber(modid = StrangeBiomez.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
@OnlyIn(Dist.CLIENT)
public class ModClientEventBusSubscriber
{
	@SubscribeEvent
	public static void setupClient(final FMLClientSetupEvent event){}

//	public static final ColorResolver BIRCH_LEAVES_COLOR_RESOLVER = (biome, x, y) -> biome != null && biome.getModifiedSpecialEffects().getGrassColorModifier() == ModGrassColorModifierEnumExtension.MAGICAL_FOREST ? 5420751 : FoliageColor.getBirchColor();

	@SubscribeEvent
	public static void registerBlockColor(final RegisterColorHandlersEvent.Block event)
	{
		event.register((blockstate, getter, pos, tintIndex) -> getCyanicBirchColor(), ModBlocks.CYANIC_BIRCH_LEAVES.get());
		event.register((blockstate, getter, pos, tintIndex) -> getter != null && pos != null ? BiomeColors.getAverageGrassColor(getter, pos) : GrassColor.getDefaultColor(), ModBlocks.CURLY_GRASS.get());
		event.register((blockstate, getter, pos, tintIndex) -> getter != null && pos != null ? BiomeColors.getAverageGrassColor(getter, blockstate.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER ? pos.below() : pos) : GrassColor.getDefaultColor(), ModBlocks.TALL_CURLY_GRASS.get());
	}

	@SubscribeEvent
	public static void registerItemColor(final RegisterColorHandlersEvent.Item event)
	{
		event.register((stack, tintIndex) -> {
			BlockState blockstate = ((BlockItem)stack.getItem()).getBlock().defaultBlockState();
			return event.getBlockColors().getColor(blockstate, null, null, tintIndex);
		}, ModBlocks.CYANIC_BIRCH_LEAVES.get(), ModBlocks.CURLY_GRASS.get());
		event.register((stack, tintIndex) -> GrassColor.get(0.5D, 1.0D), ModBlocks.TALL_CURLY_GRASS.get());
	}

//	@SubscribeEvent
//	public static void registerColorResolvers(final RegisterColorHandlersEvent.ColorResolvers event)
//	{
//		event.register(BIRCH_LEAVES_COLOR_RESOLVER);
//	}

	public static int getCyanicBirchColor()
	{
		return 5420751;
	}
}