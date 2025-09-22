package com.github.mechalopa.strangebiomez.client;

import java.awt.Color;

import javax.annotation.Nullable;

import com.github.mechalopa.strangebiomez.StrangeBiomez;
import com.github.mechalopa.strangebiomez.registry.ModBlocks;

import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.BlockPos;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.PinkPetalsBlock;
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

		event.register((blockstate, getter, pos, tintIndex) -> getRainbowPetalsColor(blockstate, getter, pos, tintIndex), ModBlocks.RAINBOW_PETALS.get());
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
		return calculateColor(getter, pos, 5420751, 4623555, 8, 0.4F);
	}

	public static int getSpookySpruceColor(@Nullable BlockAndTintGetter getter, @Nullable BlockPos pos)
	{
		return calculateColor(getter, pos, 8814946, 6513734, 8, 0.4F);
	}

	@SuppressWarnings("deprecation")
	public static int calculateColor(@Nullable BlockAndTintGetter getter, @Nullable BlockPos pos, int primaryColor, int secondaryColor, int scale, float f)
	{
		if (getter != null && pos != null)
		{
			double d0 = Math.abs(((((double)pos.getX() / (double)scale + (double)pos.getY() / (double)scale + (double)pos.getZ() / (double)scale) / 3.0D) % 1.0D + 1.0D) % 1.0D - 0.5D) * 2.0D;
			return FastColor.ARGB32.lerp(Mth.clamp((float)d0 + RandomSource.create(Mth.getSeed(pos)).nextFloat() * f * 2 - f, 0.0F, 1.0F), primaryColor, secondaryColor);
		}
		else
		{
			return FastColor.ARGB32.lerp(0.5F, primaryColor, secondaryColor);
		}
	}

	public static int getRainbowPetalsColor(BlockState state, @Nullable BlockAndTintGetter getter, @Nullable BlockPos pos, int tintIndex)
	{
		if (tintIndex == 0)
		{
			return getter != null && pos != null ? BiomeColors.getAverageGrassColor(getter, pos) : GrassColor.getDefaultColor();
		}
		else if (tintIndex >= 1 && tintIndex <= 4)
		{
			if (getter != null && pos != null)
			{
				double d0 = 0.0D;

				if (pos.getY() % 2 == 0)
				{
					d0 = pos.getX();

					switch (state.getValue(PinkPetalsBlock.FACING))
					{
					case SOUTH:
						d0 += tintIndex == 1 ? 1.0D : ((tintIndex == 2 || tintIndex == 4) ? 0.5D : 0.0D);
						break;
					case WEST:
						d0 += tintIndex == 2 ? 1.0D : ((tintIndex == 1 || tintIndex == 3) ? 0.5D : 0.0D);
						break;
					case EAST:
						d0 += tintIndex == 4 ? 1.0D : ((tintIndex == 1 || tintIndex == 3) ? 0.5D : 0.0D);
						break;
					default:
						d0 += tintIndex == 3 ? 1.0D : ((tintIndex == 2 || tintIndex == 4) ? 0.5D : 0.0D);
						break;
					}
				}
				else
				{
					d0 = -pos.getX();

					switch (state.getValue(PinkPetalsBlock.FACING))
					{
					case SOUTH:
						d0 += tintIndex == 4 ? 1.0D : ((tintIndex == 1 || tintIndex == 2) ? 0.5D : 0.0D);
						break;
					case WEST:
						d0 += tintIndex == 1 ? 1.0D : ((tintIndex == 2 || tintIndex == 4) ? 0.5D : 0.0D);
						break;
					case EAST:
						d0 += tintIndex == 3 ? 1.0D : ((tintIndex == 2 || tintIndex == 4) ? 0.5D : 0.0D);
						break;
					default:
						d0 += tintIndex == 2 ? 1.0D : ((tintIndex == 1 || tintIndex == 2) ? 0.5D : 0.0D);
						break;
					}
				}

				float hue = (float)((d0 / 8.0D + pos.getZ() / 7.0D) / 2.0D);

				if (pos.getY() % 4 >= 2)
				{
					hue *= -1.0F;
				}

		        return Color.getHSBColor(hue, 0.45F, 0.99F).getRGB();
			}
			else
			{
				return Color.getHSBColor(0.0F, 0.45F, 0.99F).getRGB();
			}
		}
		else
		{
			return -1;
		}
	}
}