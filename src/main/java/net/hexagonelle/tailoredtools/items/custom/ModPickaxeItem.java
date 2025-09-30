package net.hexagonelle.tailoredtools.items.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.TierSortingRegistry;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;

public class ModPickaxeItem extends DiggerItem {


	public ModPickaxeItem(float pAttackDamageModifier, float pAttackSpeedModifier, Tier pTier, Properties pProperties) {
		super(pAttackDamageModifier, pAttackSpeedModifier, pTier, BlockTags.MINEABLE_WITH_PICKAXE, pProperties);
	}

	public boolean canPerformAction(ItemStack stack, ToolAction toolAction) {
			return ToolActions.DEFAULT_PICKAXE_ACTIONS.contains(toolAction);
	}

	@Override
	public boolean hurtEnemy(ItemStack pStack, LivingEntity pTarget, LivingEntity pAttacker) {
		if (pStack.getDamageValue() == pStack.getMaxDamage() - 1){
			return false;
		} else if(pStack.getDamageValue() == pStack.getMaxDamage() - 2) {
			pStack.hurtAndBreak(1, pAttacker, (p_41007_) -> {
				p_41007_.broadcastBreakEvent(EquipmentSlot.MAINHAND);
			});
			return true;
		}
		pStack.hurtAndBreak(2, pAttacker, (p_41007_) -> {
			p_41007_.broadcastBreakEvent(EquipmentSlot.MAINHAND);
		});
		return true;
	}

	@Override
	public boolean mineBlock(ItemStack pStack, Level pLevel, BlockState pState, BlockPos pPos, LivingEntity pEntityLiving) {
		if (pStack.getDamageValue() == pStack.getMaxDamage() - 1){
			return false;
		} else {
			if (!pLevel.isClientSide && pState.getDestroySpeed(pLevel, pPos) != 0.0F) {
				pStack.hurtAndBreak(1, pEntityLiving, (p_40992_) -> {
					p_40992_.broadcastBreakEvent(EquipmentSlot.MAINHAND);
				});
			}
			return true;
		}
	}

	@Override
	public boolean isCorrectToolForDrops(ItemStack stack, BlockState state) {
		if (stack.getDamageValue() == stack.getMaxDamage() - 1){
			return false;
		}
		return state.is(BlockTags.MINEABLE_WITH_PICKAXE) && TierSortingRegistry.isCorrectTierForDrops(this.getTier(), state);
	}

}
