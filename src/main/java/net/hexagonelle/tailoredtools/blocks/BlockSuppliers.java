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

}
