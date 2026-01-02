package com.github.mechalopa.regionesanomalae;

import java.util.List;

import com.github.mechalopa.regionesanomalae.registry.ModBlocks;
import com.github.mechalopa.regionesanomalae.registry.ModItems;
import com.github.mechalopa.regionesanomalae.util.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.npc.VillagerTrades.ItemListing;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AdventureModePredicate;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.BasicItemListing;
import net.neoforged.neoforge.common.util.BlockSnapshot;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.RightClickBlock;
import net.neoforged.neoforge.event.village.WandererTradesEvent;

@EventBusSubscriber(modid = RegionesAnomalae.MODID)
public class ModEvents
{
	@SubscribeEvent
	public static void onRightClickBlock(RightClickBlock event)
	{
		if (event.getLevel() != null && event.getEntity() != null && event.getEntity().isShiftKeyDown())
		{
			Player player = event.getEntity();

			if (!(player instanceof ServerPlayer serverPlayer && !serverPlayer.gameMode.isSurvival() && !serverPlayer.gameMode.isCreative()))
			{
				ItemStack stack = event.getItemStack();

				if (stack.is(Items.BONE))
				{
					Level level = event.getLevel();
					UseOnContext useOnContext = new UseOnContext(player, event.getHand(), new BlockHitResult(player.getLookAngle(), event.getFace(), event.getPos(), false));

					if (!player.getAbilities().mayBuild)
					{
						AdventureModePredicate adventureModePredicate = stack.get(DataComponents.CAN_PLACE_ON);

						if (adventureModePredicate == null || !adventureModePredicate.test(new BlockInWorld(level, useOnContext.getClickedPos(), false)))
						{
							return;
						}
					}

					BlockPlaceContext context = new BlockPlaceContext(useOnContext);

					if (context.canPlace())
					{
						BlockPos pos = context.getClickedPos();
						BlockState state = ModBlocks.BURIED_BONE.get().getStateForPlacement(context);

						if (state != null && state.canSurvive(level, pos) && level.isUnobstructed(state, pos, CollisionContext.of(player)) && level.mayInteract(player, pos) && !EventHooks.onBlockPlace(player, BlockSnapshot.create(level.dimension(), level, pos), event.getFace()))
						{
							level.setBlock(pos, state, 3);
							SoundType soundtype = state.getSoundType(level, pos, player);
							level.playSound(player, pos, state.getSoundType(level, pos, player).getPlaceSound(), SoundSource.BLOCKS, (soundtype.getVolume() + 1.0F) / 2.0F, soundtype.getPitch() * 0.8F);
							level.gameEvent(GameEvent.BLOCK_PLACE, pos, GameEvent.Context.of(player, state));
							player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
							stack.consume(1, player);
							event.setCancellationResult(InteractionResult.SUCCESS);
							event.setCanceled(true);
						}
					}
				}
			}
		}
	}

	@SubscribeEvent
	public static void onFinalizeSpawn(FinalizeSpawnEvent event)
	{
		if (!event.isCanceled() && event.getLevel() != null && !event.getLevel().isClientSide() && event.getLevel() instanceof ServerLevel serverLevel && (event.getSpawnType() == MobSpawnType.NATURAL || event.getSpawnType() == MobSpawnType.CHUNK_GENERATION || event.getSpawnType() == MobSpawnType.EVENT || event.getSpawnType() == MobSpawnType.JOCKEY || event.getSpawnType() == MobSpawnType.PATROL || event.getSpawnType() == MobSpawnType.REINFORCEMENT || event.getSpawnType() == MobSpawnType.STRUCTURE))
		{
			Mob mob = event.getEntity();

			if (mob != null && serverLevel.getBiome(mob.blockPosition()).is(ModTags.BiomeTags.MOBS_SPAWN_EQUIPPED_WITH_CARVED_PUMPKIN) && mob.getType().is(ModTags.EntityTypeTags.CAN_SPAWN_EQUIPPED_WITH_CARVED_PUMPKIN) && mob.getItemBySlot(EquipmentSlot.HEAD).isEmpty())
			{
				RandomSource randomsource = serverLevel.getRandom();

				if (randomsource.nextFloat() < 0.25F)
				{
					mob.setItemSlot(EquipmentSlot.HEAD, new ItemStack(randomsource.nextFloat() < 0.1F ? Blocks.JACK_O_LANTERN : Blocks.CARVED_PUMPKIN));
					mob.setDropChance(EquipmentSlot.HEAD, 0.0F);
				}
			}
		}
	}

	@SubscribeEvent
	public static void onWandererTrades(WandererTradesEvent event)
	{
		if (ModConfigs.cachedServer.ADDITIONAL_WANDERER_TRADES)
		{
			List<ItemListing> genericTrades = event.getGenericTrades();
			genericTrades.add(new BasicItemListing(5, new ItemStack(ModItems.MYSTICAL_BIRCH_SAPLING.get()), 8, 1, 0.05F));
			genericTrades.add(new BasicItemListing(5, new ItemStack(ModItems.SPOOKY_SPRUCE_SAPLING.get()), 8, 1, 0.05F));
			genericTrades.add(new BasicItemListing(5, new ItemStack(ModItems.UMBRAL_TREE_SAPLING.get()), 8, 1, 0.05F));
			genericTrades.add(new BasicItemListing(2, new ItemStack(ModItems.SPELLFLOWER.get()), 8, 1, 0.05F));
			genericTrades.add(new BasicItemListing(2, new ItemStack(ModItems.BUBBLEBUD.get()), 8, 1, 0.05F));
			genericTrades.add(new BasicItemListing(2, new ItemStack(ModItems.GHOSTLY_ARUM.get()), 8, 1, 0.05F));
			genericTrades.add(new BasicItemListing(5, new ItemStack(ModItems.UMBRAFFLESIA.get()), 5, 1, 0.05F));
			genericTrades.add(new BasicItemListing(2, new ItemStack(ModItems.LIME_GLOWCAP.get(), 3), 4, 1, 0.05F));
			genericTrades.add(new BasicItemListing(2, new ItemStack(ModItems.SKYBLUE_GLOWCAP.get(), 3), 4, 1, 0.05F));
			genericTrades.add(new BasicItemListing(2, new ItemStack(ModItems.PINK_GLOWCAP.get(), 3), 4, 1, 0.05F));
		}
	}
}