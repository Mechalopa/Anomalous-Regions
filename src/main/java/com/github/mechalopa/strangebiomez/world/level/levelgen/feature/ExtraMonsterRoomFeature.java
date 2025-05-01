package com.github.mechalopa.strangebiomez.world.level.levelgen.feature;

import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

import com.github.mechalopa.strangebiomez.StrangeBiomez;
import com.github.mechalopa.strangebiomez.registry.ModDataMaps;
import com.github.mechalopa.strangebiomez.util.ModLootTables;
import com.github.mechalopa.strangebiomez.world.level.levelgen.feature.configurations.ExtraMonsterRoomConfiguration;
import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.Weight;
import net.minecraft.util.random.WeightedEntry;
import net.minecraft.util.random.WeightedRandom;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.neoforged.neoforge.registries.datamaps.DataMapsUpdatedEvent;

public class ExtraMonsterRoomFeature extends Feature<ExtraMonsterRoomConfiguration>
{
	private static List<MobEntry> extraMonsterRoomMobs = List.of();
	private static final BlockState AIR = Blocks.CAVE_AIR.defaultBlockState();

	public ExtraMonsterRoomFeature(Codec<ExtraMonsterRoomConfiguration> codec)
	{
		super(codec);
	}

	@SuppressWarnings("deprecation")
	@Override
	public boolean place(FeaturePlaceContext<ExtraMonsterRoomConfiguration> context)
	{
		Predicate<BlockState> predicate = Feature.isReplaceable(BlockTags.FEATURES_CANNOT_REPLACE);
		BlockPos blockpos = context.origin();
		RandomSource randomsource = context.random();
		WorldGenLevel worldgenlevel = context.level();
		ExtraMonsterRoomConfiguration config = context.config();
		final int j = randomsource.nextInt(2) + 2;
		final int k = -j - 1;
		final int l = j + 1;
		final int k1 = randomsource.nextInt(2) + 2;
		final int l1 = -k1 - 1;
		final int i2 = k1 + 1;
		int j2 = 0;

		for (int k2 = k; k2 <= l; k2++)
		{
			for (int l2 = -1; l2 <= 4; l2++)
			{
				for (int i3 = l1; i3 <= i2; i3++)
				{
					BlockPos blockpos1 = blockpos.offset(k2, l2, i3);
					boolean flag1 = worldgenlevel.getBlockState(blockpos1).isSolid();

					if (l2 == -1 && !flag1)
					{
						return false;
					}

					if (l2 == 4 && !flag1)
					{
						return false;
					}

					if ((k2 == k || k2 == l || i3 == l1 || i3 == i2) && l2 == 0 && worldgenlevel.isEmptyBlock(blockpos1) && worldgenlevel.isEmptyBlock(blockpos1.above()))
					{
						j2++;
					}
				}
			}
		}

		if (j2 >= 1 && j2 <= 5)
		{
			for (int k3 = k; k3 <= l; k3++)
			{
				for (int i4 = 3; i4 >= -1; i4--)
				{
					for (int k4 = l1; k4 <= i2; k4++)
					{
						BlockPos blockpos3 = blockpos.offset(k3, i4, k4);
						BlockState blockstate = worldgenlevel.getBlockState(blockpos3);

						if (k3 == k || i4 == -1 || k4 == l1 || k3 == l || i4 == 4 || k4 == i2)
						{
							if (blockpos3.getY() >= worldgenlevel.getMinBuildHeight() && !worldgenlevel.getBlockState(blockpos3.below()).isSolid())
							{
								worldgenlevel.setBlock(blockpos3, AIR, 2);
							}
							else if (blockstate.isSolid() && !blockstate.is(Blocks.CHEST))
							{
								if (i4 == -1)
								{
									this.safeSetBlock(worldgenlevel, blockpos3, config.floorProvider().getState(randomsource, blockpos3), predicate);
								}
								else
								{
									this.safeSetBlock(worldgenlevel, blockpos3, config.wallProvider().getState(randomsource, blockpos3), predicate);
								}
							}
						}
						else if (!blockstate.is(Blocks.CHEST) && !blockstate.is(Blocks.SPAWNER))
						{
							this.safeSetBlock(worldgenlevel, blockpos3, AIR, predicate);
						}
					}
				}
			}

			for (int l3 = 0; l3 < config.chestCount(); l3++)
			{
				for (int j4 = 0; j4 < 3; j4++)
				{
					int l4 = blockpos.getX() + randomsource.nextInt(j * 2 + 1) - j;
					int i5 = blockpos.getY();
					int j5 = blockpos.getZ() + randomsource.nextInt(k1 * 2 + 1) - k1;
					BlockPos blockpos2 = new BlockPos(l4, i5, j5);

					if (worldgenlevel.isEmptyBlock(blockpos2))
					{
						int j3 = 0;

						for (Direction direction : Direction.Plane.HORIZONTAL)
						{
							if (worldgenlevel.getBlockState(blockpos2.relative(direction)).isSolid())
							{
								j3++;
							}
						}

						if (j3 == 1)
						{
							this.safeSetBlock(worldgenlevel, blockpos2, StructurePiece.reorient(worldgenlevel, blockpos2, Blocks.CHEST.defaultBlockState()), predicate);
							RandomizableContainer.setBlockEntityLootTable(worldgenlevel, randomsource, blockpos2, ModLootTables.EXTRA_SIMPLE_DUNGEON);
							break;
						}
					}
				}
			}

			this.setSpawner(worldgenlevel, blockpos, predicate, randomsource);

			if (randomsource.nextFloat() < config.doubleSpawnerChance())
			{
				this.setSpawner(worldgenlevel, blockpos.above(), predicate, randomsource);
			}

			placeSusGravel(worldgenlevel, blockpos.east().below(), randomsource, config.suspiciousGravelChance());
			placeSusGravel(worldgenlevel, blockpos.south().below(), randomsource, config.suspiciousGravelChance());
			placeSusGravel(worldgenlevel, blockpos.west().below(), randomsource, config.suspiciousGravelChance());
			placeSusGravel(worldgenlevel, blockpos.north().below(), randomsource, config.suspiciousGravelChance());

			return true;
		}
		else
		{
			return false;
		}
	}

	private void setSpawner(WorldGenLevel worldgenlevel, BlockPos pos, Predicate<BlockState> predicate, RandomSource random)
	{
		this.safeSetBlock(worldgenlevel, pos, Blocks.SPAWNER.defaultBlockState(), predicate);

		if (worldgenlevel.getBlockEntity(pos) instanceof SpawnerBlockEntity spawnerblockentity)
		{
			spawnerblockentity.setEntityId(this.randomEntityId(random), random);
		}
		else
		{
			StrangeBiomez.LOGGER.error("Failed to fetch mob spawner entity at ({}, {}, {})", pos.getX(), pos.getY(), pos.getZ());
		}
	}

	@SuppressWarnings("deprecation")
	private static void placeSusGravel(WorldGenLevel level, BlockPos pos, RandomSource random, float chance)
	{
		if (random.nextFloat() < chance && level.getBlockState(pos.below()).isSolid())
		{
			level.setBlock(pos, Blocks.SUSPICIOUS_GRAVEL.defaultBlockState(), 3);
			level.getBlockEntity(pos, BlockEntityType.BRUSHABLE_BLOCK).ifPresent(p -> p.setLootTable(ModLootTables.EXTRA_MONSTER_ROOM_ARCHAEOLOGY, pos.asLong()));
		}
	}

	private EntityType<?> randomEntityId(RandomSource random)
	{
		return getRandomMonsterRoomMob(random);
	}

	public static void refreshMobList(DataMapsUpdatedEvent event)
	{
		event.ifRegistry(Registries.ENTITY_TYPE, registry -> extraMonsterRoomMobs = registry.getDataMap(ModDataMaps.EXTRA_MONSTER_ROOM_MOBS).entrySet().stream().map((entry) -> {
			EntityType<?> type = Objects.requireNonNull(registry.get(entry.getKey()), "Nonexistent entity " + entry.getKey() + " in extra monster room datamap!");
			return new MobEntry(type, entry.getValue().weight());
		}).toList());
	}

	public static EntityType<?> getRandomMonsterRoomMob(RandomSource random)
	{
		MobEntry mob = WeightedRandom.getRandomItem(random, extraMonsterRoomMobs).orElseThrow();
		return mob.type;
	}

	public record MobEntry(EntityType<?> type, Weight weight) implements WeightedEntry
	{
		@Override
		public Weight getWeight()
		{
			return this.weight;
		}
	}
}