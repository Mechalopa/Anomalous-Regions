package com.github.mechalopa.regionesanomalae.world.level.block;

import com.github.mechalopa.regionesanomalae.registry.ModParticleTypes;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class UmbrafflesiaBlock extends Block
{
	public static final MapCodec<UmbrafflesiaBlock> CODEC = simpleCodec(UmbrafflesiaBlock::new);
	private static final VoxelShape SHAPE = Block.box(2.0D, 13.0D, 2.0D, 14.0D, 16.0D, 14.0D);
	private static final int PARTICLE_XZ_RADIUS = 10;
	private static final int PARTICLE_Y_MAX = 10;

	public UmbrafflesiaBlock(BlockBehaviour.Properties properties)
	{
		super(properties);
	}

	@Override
	public MapCodec<UmbrafflesiaBlock> codec()
	{
		return CODEC;
	}

	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos)
	{
		BlockPos pos1 = pos.above();
		BlockState state1 = level.getBlockState(pos1);
		return (Block.canSupportCenter(level, pos1, Direction.DOWN) || state1.is(BlockTags.LEAVES)) && !level.isWaterAt(pos);
	}

	@Override
	protected BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos)
	{
		return facing == Direction.UP && !this.canSurvive(state, level, currentPos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, facing, facingState, level, currentPos, facingPos);
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random)
	{
		int i = pos.getX();
		int j = pos.getY();
		int k = pos.getZ();
		BlockPos.MutableBlockPos mutablepos = new BlockPos.MutableBlockPos();

		for (int l = 1; l <= 5; l++)
		{
			mutablepos.set(i, j - l, k);

			if (!level.getBlockState(mutablepos).isCollisionShapeFullBlock(level, mutablepos))
			{
				for (int i1 = 0; i1 < 2; i1++)
				{
					double d0 = mutablepos.getX() + 0.5D + (random.nextDouble() - 0.5D) * 0.625D;
					double d1 = mutablepos.getY() + 0.7D + random.nextDouble();
					double d2 = mutablepos.getZ() + 0.5D + (random.nextDouble() - 0.5D) * 0.625D;
					level.addParticle(ParticleTypes.MYCELIUM, d0, d1, d2, 0.0D, 0.0D, 0.0D);
				}
			}
			else
			{
				break;
			}
		}

		for (int j1 = 0; j1 < 14; j1++)
		{
			mutablepos.set(i + Mth.nextInt(random, -PARTICLE_XZ_RADIUS, PARTICLE_XZ_RADIUS), j - random.nextInt(PARTICLE_Y_MAX), k + Mth.nextInt(random, -PARTICLE_XZ_RADIUS, PARTICLE_XZ_RADIUS));

			if (!level.getBlockState(mutablepos).isCollisionShapeFullBlock(level, mutablepos))
			{
				level.addParticle(ModParticleTypes.UMBRAFFLESIA_AIR.get(), mutablepos.getX() + random.nextDouble(), mutablepos.getY() + random.nextDouble(), mutablepos.getZ() + random.nextDouble(), 0.0D, 0.0D, 0.0D);
			}
		}
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
	{
		return SHAPE;
	}

	@Override
	public boolean isFlammable(BlockState state, BlockGetter getter, BlockPos pos, Direction direction)
	{
		return true;
	}

	@Override
	public int getFlammability(BlockState state, BlockGetter getter, BlockPos pos, Direction direction)
	{
		return 100;
	}

	@Override
	public int getFireSpreadSpeed(BlockState state, BlockGetter getter, BlockPos pos, Direction direction)
	{
		return 60;
	}

	public static Block create()
	{
		return new UmbrafflesiaBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).instabreak().noCollission().sound(SoundType.SPORE_BLOSSOM).pushReaction(PushReaction.DESTROY));
	}
}