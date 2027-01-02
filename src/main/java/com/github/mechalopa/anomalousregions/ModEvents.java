package com.github.mechalopa.anomalousregions;

import com.github.mechalopa.anomalousregions.registry.ModAttachmentTypes;
import com.github.mechalopa.anomalousregions.util.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.equine.SkeletonHorse;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = AnomalousRegions.MODID)
public class ModEvents
{
	private static final Identifier NATURALLY_SPAWNED_SKELETON_HORSE_PENALTY_ID = Identifier.fromNamespaceAndPath(AnomalousRegions.MODID, "naturally_spawned_skeleton_horse_penalty");

	@SubscribeEvent
	public static void onFinalizeSpawn(final FinalizeSpawnEvent event)
	{
		if (!event.isCanceled() && event.getLevel() != null && !event.getLevel().isClientSide() && event.getLevel() instanceof ServerLevel serverLevel && (event.getSpawnType() == EntitySpawnReason.NATURAL || event.getSpawnType() == EntitySpawnReason.CHUNK_GENERATION || event.getSpawnType() == EntitySpawnReason.EVENT || event.getSpawnType() == EntitySpawnReason.JOCKEY || event.getSpawnType() == EntitySpawnReason.MOB_SUMMONED || event.getSpawnType() == EntitySpawnReason.PATROL || event.getSpawnType() == EntitySpawnReason.REINFORCEMENT || event.getSpawnType() == EntitySpawnReason.STRUCTURE))
		{
			Mob mob = event.getEntity();
			RandomSource random = serverLevel.getRandom();

			if (mob != null)
			{
				if (serverLevel.getBiome(mob.blockPosition()).is(ModTags.BiomeTags.SPAWNS_MOBS_WITH_CARVED_PUMPKIN) && mob.is(ModTags.EntityTypeTags.CAN_SPAWN_WEARING_CARVED_PUMPKIN) && mob.getItemBySlot(EquipmentSlot.HEAD).isEmpty())
				{
					if (random.nextFloat() < 0.25F)
					{
						mob.setItemSlot(EquipmentSlot.HEAD, new ItemStack(random.nextFloat() < 0.1F ? Blocks.JACK_O_LANTERN : Blocks.CARVED_PUMPKIN));
						mob.setDropChance(EquipmentSlot.HEAD, 0.0F);
					}
				}

				if (event.getSpawnType() == EntitySpawnReason.NATURAL && !mob.isVehicle() && !mob.isPassenger() && serverLevel.getBiome(mob.blockPosition()).is(ModTags.BiomeTags.SPAWNS_SKELETON_HORSEMEN_NATURALLY) && mob.is(ModTags.EntityTypeTags.CAN_SPAWN_AS_SKELETON_HORSEMAN))
				{
					BlockPos pos = mob.blockPosition();

					if (serverLevel.canSeeSky(pos))
					{
						if (serverLevel.noCollision(EntityTypes.SKELETON_HORSE.getSpawnAABB(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5)))
						{
							if (random.nextFloat() < 0.1F)
							{
								SkeletonHorse skeletonHorse = EntityTypes.SKELETON_HORSE.create(serverLevel, EntitySpawnReason.NATURAL);

								if (skeletonHorse != null)
								{
									skeletonHorse.setPos(pos.getX(), pos.getY(), pos.getZ());
									skeletonHorse.finalizeSpawn(serverLevel, event.getDifficulty(), EntitySpawnReason.JOCKEY, null);
									skeletonHorse.setTamed(true);
									skeletonHorse.setAge(0);
									skeletonHorse.setData(ModAttachmentTypes.IS_NATURALLY_SPAWNED_SKELETON_HORSE.get(), true);
									skeletonHorse.getAttribute(Attributes.MAX_HEALTH).addOrReplacePermanentModifier(new AttributeModifier(NATURALLY_SPAWNED_SKELETON_HORSE_PENALTY_ID, -7.0D, AttributeModifier.Operation.ADD_VALUE));
									mob.startRiding(skeletonHorse, true, true);
									serverLevel.addFreshEntity(skeletonHorse);

									if (mob.getItemBySlot(EquipmentSlot.HEAD).isEmpty())
									{
										mob.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.CHAINMAIL_HELMET));
									}
								}
							}
						}
					}
				}
			}
		}
	}

	@SubscribeEvent
	public static void onEntityInteract(final PlayerInteractEvent.EntityInteract event)
	{
		if (!event.isCanceled())
		{
			if (event.getTarget() instanceof SkeletonHorse skeletonHorse)
			{
				if (skeletonHorse.hasData(ModAttachmentTypes.IS_NATURALLY_SPAWNED_SKELETON_HORSE.get()) && !(skeletonHorse.getFirstPassenger() instanceof Mob))
				{
					skeletonHorse.setPersistenceRequired();
					skeletonHorse.removeData(ModAttachmentTypes.IS_NATURALLY_SPAWNED_SKELETON_HORSE.get());
				}
			}
		}
	}
}