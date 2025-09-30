package net.hexagonelle.tailoredtools.blocks;

import net.hexagonelle.tailoredtools.items.ItemRegisterMethods;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

import static net.hexagonelle.tailoredtools.blocks.BlockRegistry.*;

public class BlockRegisterMethods {

	// METHODS TO REGISTER BLOCKS //

	// registers a block and places the corresponding RegistryObject in the HashMap by blockId
	public static RegistryObject<Block> registerBlock(
		String blockId,
		Supplier<Block> blockSupplier
	){
		RegistryObject<Block> blockRegistryObject = BLOCKS.register(blockId,blockSupplier);
		BLOCK_MAP.put(blockId, blockRegistryObject);
		return blockRegistryObject;
	}

	public static void registerBlockWithItem(
		String blockId,
		Supplier<Block> blockSupplier
	){
		ItemRegisterMethods.registerBlockItem(blockId,registerBlock(blockId, blockSupplier));
	}

	public static void registerBlockWithItemWithModTab(
		String blockId,
		Supplier<Block> blockSupplier,
		String creativeTabKey
	){
		RegistryObject<Block> blockRegistryObject = registerBlock(blockId, blockSupplier);
		ItemRegisterMethods.registerBlockItemWithModTab(blockId,blockRegistryObject,creativeTabKey);
	}

	public static void registerBlockWithItemWithVanillaTab(
		String blockId,
		Supplier<Block> blockSupplier,
		CreativeModeTab creativeTab
	){
		ItemRegisterMethods.registerBlockItemWithVanillaTab(blockId,registerBlock(blockId, blockSupplier),creativeTab);
	}

}
