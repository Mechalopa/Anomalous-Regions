package com.github.mechalopa.strangebiomez.world.level.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Silverfish;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.InfestedBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class DenseInfestedBlock extends InfestedBlock
{
	private final Block dummyInfestedBlock;

	public DenseInfestedBlock(Block hostBlock, Block dummyInfestedBlock, BlockBehaviour.Properties properties)
	{
		super(hostBlock, properties);
		this.dummyInfestedBlock = dummyInfestedBlock;
	}

	@Override
	public Block getHostBlock()
	{
		return this.dummyInfestedBlock instanceof InfestedBlock ? ((InfestedBlock)this.dummyInfestedBlock).getHostBlock() : super.getHostBlock();
	}

	@Override
	public void spawnInfestation(ServerLevel level, BlockPos pos)
	{
		for (int i = 0; i < level.getRandom().nextInt(2) + 2; ++i)
		{
			Silverfish silverfish = EntityType.SILVERFISH.create(level);

			if (silverfish != null)
			{
				silverfish.moveTo(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, level.getRandom().nextFloat() * 360.0F, 0.0F);
				level.addFreshEntity(silverfish);
				silverfish.spawnAnim();
			}
		}
	}
}