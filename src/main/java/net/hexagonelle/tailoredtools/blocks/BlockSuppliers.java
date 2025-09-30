package net.hexagonelle.tailoredtools.blocks;


import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;

// Methods for creating block instances

public class BlockSuppliers {

	public static Block createBasicBlock(){
		return new Block(BlockBehaviour.Properties.copy(Blocks.STONE));
	}

	public static <T extends Animal> BabySluiceBlock createBabySluiceBlock(EntityType<T> animal){
		return new BabySluiceBlock(animal, BlockBehaviour.Properties.copy(Blocks.STONE));
	}
	public static <T extends Animal> AdultStepBlock createAdultStepBlock(EntityType<T> animal){
		return new AdultStepBlock(
			animal,
			BlockBehaviour.Properties
				.copy(Blocks.STONE)
				.jumpFactor(AdultStepBlock.jumpMultiplier)
		);
	}

}
