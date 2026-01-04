package com.github.mechalopa.regionesanomalae.client;

import java.awt.Color;

import javax.annotation.Nullable;

import com.github.mechalopa.regionesanomalae.RegionesAnomalae;
import com.github.mechalopa.regionesanomalae.client.particle.AirParticle;
import com.github.mechalopa.regionesanomalae.client.particle.ColoredAirBubbleParticle;
import com.github.mechalopa.regionesanomalae.client.particle.EnchantmentPortalParticle;
import com.github.mechalopa.regionesanomalae.registry.ModBlocks;
import com.github.mechalopa.regionesanomalae.registry.ModParticleTypes;
import com.github.mechalopa.regionesanomalae.util.ModUtils;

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
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

@EventBusSubscriber(modid = RegionesAnomalae.MODID)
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
		event.register((blockstate, getter, pos, tintIndex) -> ModUtils.getUmbralColor(), ModBlocks.UMBRAL_LEAVES.get());
		event.register((blockstate, getter, pos, tintIndex) -> getter != null && pos != null ? BiomeColors.getAverageGrassColor(getter, pos) : GrassColor.getDefaultColor(), ModBlocks.CURLY_GRASS.get(), ModBlocks.SHORT_GLITTER_GRASS.get());
		event.register((blockstate, getter, pos, tintIndex) -> getter != null && pos != null ? BiomeColors.getAverageGrassColor(getter, blockstate.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER ? pos.below() : pos) : GrassColor.getDefaultColor(), ModBlocks.TALL_CURLY_GRASS.get(), ModBlocks.TALL_GLITTER_GRASS.get());
		event.register((blockstate, getter, pos, tintIndex) -> getRainbowPetalsColor(blockstate, getter, pos, tintIndex), ModBlocks.RAINBOW_PETALS.get());
	}

	@SubscribeEvent
	public static void registerItemColor(final RegisterColorHandlersEvent.Item event)
	{
		event.register((stack, tintIndex) -> {
			BlockState blockstate = ((BlockItem)stack.getItem()).getBlock().defaultBlockState();
			return event.getBlockColors().getColor(blockstate, null, null, tintIndex);
		}, ModBlocks.MYSTICAL_BIRCH_LEAVES.get(), ModBlocks.SPOOKY_SPRUCE_LEAVES.get(), ModBlocks.UMBRAL_LEAVES.get(), ModBlocks.CURLY_GRASS.get());
		event.register((stack, tintIndex) -> {
			if (tintIndex > 0)
			{
				return -1;
			}

			BlockState blockstate = ((BlockItem)stack.getItem()).getBlock().defaultBlockState();
			return event.getBlockColors().getColor(blockstate, null, null, tintIndex);
		}, ModBlocks.SHORT_GLITTER_GRASS.get());
		event.register((stack, tintIndex) -> GrassColor.get(0.5D, 1.0D), ModBlocks.TALL_CURLY_GRASS.get());
		event.register((stack, tintIndex) -> tintIndex > 0 ? -1 : GrassColor.get(0.5D, 1.0D), ModBlocks.TALL_GLITTER_GRASS.get());
	}

	public static int getMysticalBirchColor(@Nullable BlockAndTintGetter getter, @Nullable BlockPos pos)
	{
		return calculateColor(getter, pos, ModUtils.getMysticalBirchPrimaryColor(), ModUtils.getMysticalBirchSecondaryColor(), 8, 0.4F);
	}

	public static int getSpookySpruceColor(@Nullable BlockAndTintGetter getter, @Nullable BlockPos pos)
	{
		return calculateColor(getter, pos, ModUtils.getSpookySprucePrimaryColor(), ModUtils.getSpookySpruceSecondaryColor(), 8, 0.4F);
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
				int facing = state.getValue(PinkPetalsBlock.FACING).get2DDataValue();
				double x = pos.getX() + (((tintIndex == facing + 1) || (tintIndex == (facing > 2 ? 1 : facing + 2))) ? 0.25D : -0.25D);
				double z = pos.getZ() + (((tintIndex == (facing < 1 ? 4 : facing)) || (tintIndex == facing + 1)) ? 0.25D : -0.25D);
				int yRemainder = pos.getY() % 8;

				if (yRemainder < 0)
				{
					yRemainder += 8;
				}

				float rad = (float)Math.PI * (yRemainder * 2 + 1) / 8.0F;
				double xScale = Mth.sin(rad) * 10.0F;
				double zScale = Mth.cos(rad) * 10.0F;
				float hue = (float)((x / xScale / 2.0D + z / zScale / 2.0D) % 1.0D);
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

	@SubscribeEvent
	public static void registerParticleProviders(final RegisterParticleProvidersEvent event)
	{
		event.registerSpriteSet(ModParticleTypes.ENCHANTMENT_PORTAL.get(), EnchantmentPortalParticle.Provider::new);
		event.registerSpriteSet(ModParticleTypes.GLOWCAP_AIR.get(), AirParticle.GlowcapAirParticleProvider::new);
		event.registerSpriteSet(ModParticleTypes.RAINBOW_AIR_BUBBLE.get(), ColoredAirBubbleParticle.RainbowAirBubbleParticleProvider::new);
		event.registerSpriteSet(ModParticleTypes.UMBRAFFLESIA_AIR.get(), AirParticle.UmbrafflesiaAirParticleProvider::new);
	}
}