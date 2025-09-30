package net.hexagonelle.tailoredtools.items;

import net.hexagonelle.tailoredtools.items.custom.ModPickaxeItem;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;

public class ItemSuppliers {

	public static Item simpleItem(){
		return new Item(new Item.Properties());
	}

	// A method that creates a new BlockItem, given some RegistryObject<Block>
	public static <T extends Block> Item createBlockItem(RegistryObject<T> blockRegistryObject){
		return new BlockItem(blockRegistryObject.get(), new Item.Properties());
	}

	public static Item createModPickaxeItem(Tier tier, int attackDamageModifier, float attackSpeedModifier){
		return new ModPickaxeItem(attackDamageModifier, attackSpeedModifier, tier, new Item.Properties());
	}

}
