package net.hexagonelle.tailoredtools.items;

import net.hexagonelle.tailoredtools.creativetabs.CreativeTabRegistry;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

import static net.hexagonelle.tailoredtools.items.ItemRegistry.*;
import static net.hexagonelle.tailoredtools.items.ItemSuppliers.*;

public class ItemRegisterMethods {

	// registers an item and places the corresponding RegistryObject in the HashMap by itemId
	public static RegistryObject<Item> registerItem(
		String itemId,
		Supplier<Item> itemSupplier
	){
		RegistryObject<Item> itemRegistryObject = ITEMS.register(itemId,itemSupplier);
		ITEM_MAP.put(itemId, itemRegistryObject);
		return itemRegistryObject;
	}

	public static RegistryObject<Item> registerBlockItem(
		String itemId,
		RegistryObject<Block> blockRegistryObject
	){
		return registerItem(itemId,()-> createBlockItem(blockRegistryObject));
	}

	public static RegistryObject<Item> registerItemWithModTab(
		String itemId,
		Supplier<Item> itemSupplier,
		String creativeTabKey
	){
		RegistryObject<Item> itemRegistryObject = registerItem(itemId, itemSupplier);
		CreativeTabRegistry.ITEM_MODTAB_MAP.put(itemRegistryObject,creativeTabKey);
		return itemRegistryObject;
	}

	public static RegistryObject<Item> registerBlockItemWithModTab(
		String itemId,
		RegistryObject<Block> blockRegistryObject,
		String creativeTabKey
	){
		return registerItemWithModTab(itemId,()-> createBlockItem(blockRegistryObject),creativeTabKey);
	}

	public static RegistryObject<Item> registerItemWithVanillaTab(
		String itemId,
		Supplier<Item> itemSupplier,
		CreativeModeTab creativeTab
	){
		RegistryObject<Item> itemRegistryObject = registerItem(itemId, itemSupplier);
		CreativeTabRegistry.ITEM_VANILLATAB_MAP.put(itemRegistryObject,creativeTab);
		return itemRegistryObject;
	}

	public static RegistryObject<Item> registerBlockItemWithVanillaTab(
		String itemId,
		RegistryObject<Block> blockRegistryObject,
		CreativeModeTab creativeTab
	){
		return registerItemWithVanillaTab(itemId,()-> createBlockItem(blockRegistryObject),creativeTab);
	}

}