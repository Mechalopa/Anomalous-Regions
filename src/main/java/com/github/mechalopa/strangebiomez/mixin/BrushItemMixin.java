package com.github.mechalopa.strangebiomez.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import com.github.mechalopa.strangebiomez.world.level.block.PileBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BrushItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

@Mixin(BrushItem.class)
public abstract class BrushItemMixin
{
	@Inject(method = "onUseTick", at = @At(value = "INVOKE", target="Lnet/minecraft/world/level/Level;playSound(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;)V"), cancellable = true, locals = LocalCapture.CAPTURE_FAILEXCEPTION)
	private void strangebiomez_onUseTick(Level level, LivingEntity livingEntity, ItemStack stack, int remainingUseDuration, CallbackInfo info, Player player, HitResult hitresult, BlockHitResult blockhitresult, int i, boolean flag, BlockPos blockpos, BlockState blockstate, HumanoidArm humanoidarm, SoundEvent soundevent)
	{
		if (blockstate.getBlock() instanceof PileBlock pileblock)
		{
			level.playSound(player, blockpos, SoundEvents.BRUSH_GRAVEL, SoundSource.BLOCKS);

			if (!level.isClientSide())
			{
				BlockPos blockpos1 = blockpos;

				while (level.getBlockState(blockpos1.above()).is(pileblock))
				{
					blockpos1 = blockpos1.above();
				}

				BlockState blockstate1 = level.getBlockState(blockpos1);
				boolean flag1 = false;
				int j = blockstate1.getValue(PileBlock.LAYERS);

				if (j > 1)
				{
					flag1 = level.setBlock(blockpos1, blockstate1.setValue(PileBlock.LAYERS, Integer.valueOf(Math.min(8, j - 1))), 3);
				}
				else
				{
					flag1 = level.setBlock(blockpos1, (level.getFluidState(blockpos1).isEmpty() ? Blocks.AIR : Blocks.WATER).defaultBlockState(), 3);
				}

				if (flag1)
				{
					Block.popResource(level, blockpos, new ItemStack(pileblock.asItem()));
					EquipmentSlot equipmentslot = stack.equals(player.getItemBySlot(EquipmentSlot.OFFHAND)) ? EquipmentSlot.OFFHAND : EquipmentSlot.MAINHAND;
					stack.hurtAndBreak(1, player, equipmentslot);
				}
			}

			info.cancel();
		}
	}
}