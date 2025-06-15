package com.github.mechalopa.strangebiomez.client;

import javax.annotation.Nullable;

import com.github.mechalopa.strangebiomez.StrangeBiomez;
import com.github.mechalopa.strangebiomez.registry.ModBlocks;

import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.BlockPos;
import net.minecraft.util.FastColor;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.biome.Biome;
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

	@SubscribeEvent
	public static void registerBlockColor(final RegisterColorHandlersEvent.Block event)
	{
		event.register((blockstate, getter, pos, tintIndex) -> getMysticalBirchColor(getter, pos), ModBlocks.MYSTICAL_BIRCH_LEAVES.get());
		event.register((blockstate, getter, pos, tintIndex) -> getSpookySpruceColor(getter, pos), ModBlocks.SPOOKY_SPRUCE_LEAVES.get());
		event.register((blockstate, getter, pos, tintIndex) -> getter != null && pos != null ? BiomeColors.getAverageGrassColor(getter, pos) : GrassColor.getDefaultColor(), ModBlocks.CURLY_GRASS.get());
		event.register((blockstate, getter, pos, tintIndex) -> getter != null && pos != null ? BiomeColors.getAverageGrassColor(getter, blockstate.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER ? pos.below() : pos) : GrassColor.getDefaultColor(), ModBlocks.TALL_CURLY_GRASS.get());
	}

	@SubscribeEvent
	public static void registerItemColor(final RegisterColorHandlersEvent.Item event)
	{
		event.register((stack, tintIndex) -> {
			BlockState blockstate = ((BlockItem)stack.getItem()).getBlock().defaultBlockState();
			return event.getBlockColors().getColor(blockstate, null, null, tintIndex);
		}, ModBlocks.MYSTICAL_BIRCH_LEAVES.get(), ModBlocks.SPOOKY_SPRUCE_LEAVES.get(), ModBlocks.CURLY_GRASS.get());
		event.register((stack, tintIndex) -> GrassColor.get(0.5D, 1.0D), ModBlocks.TALL_CURLY_GRASS.get());
	}

	public static int getMysticalBirchColor(@Nullable BlockAndTintGetter getter, @Nullable BlockPos pos)
	{
		return calculateColor(getter, pos, 0.15D, 0.15D, 5420751, 5353417);
	}

	public static int getSpookySpruceColor(@Nullable BlockAndTintGetter getter, @Nullable BlockPos pos)
	{
		return calculateColor(getter, pos, 0.09D, 0.09D, 8814946, 7237710);
	}

	public static int calculateColor(@Nullable BlockAndTintGetter getter, @Nullable BlockPos pos, double scaleX, double scaleZ, int primaryColor, int secondaryColor)
	{
		if (getter != null && pos != null)
		{
			return calculateColor(pos.getX(), pos.getY(), pos.getZ(), scaleX, scaleZ, primaryColor, secondaryColor);
		}
		else
		{
			return FastColor.ARGB32.lerp(0.5F, primaryColor, secondaryColor);
		}
	}

	@SuppressWarnings("removal")
	public static int calculateColor(double x, double y, double z, double scaleX, double scaleZ, int primaryColor, int secondaryColor)
	{
		return FastColor.ARGB32.lerp((float)(0.5D * (Biome.BIOME_INFO_NOISE.getValue(x * scaleX + y * (scaleX / 2.0D), z * scaleZ + y * (scaleZ / 2.0D), false) + 1.0D)), primaryColor, secondaryColor);
	}
}