package net.hexagonelle.tailoredtools.items;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;

import static net.hexagonelle.tailoredtools.Constants.*;
import static net.hexagonelle.tailoredtools.items.ItemRegisterMethods.*;
import static net.hexagonelle.tailoredtools.items.ItemSuppliers.*;

public class ItemRegistry {

	// Creates the register that holds the items
	public static final DeferredRegister<Item> ITEMS =
		DeferredRegister.create(Registries.ITEM, MODID);

	// A method that will register the DeferredRegister<Item> to the mod event bus
	public static void register(IEventBus eventBus){ITEMS.register(eventBus);}

	// Creates a hashmap so that we can refer to a RegistryObject by a string
	public static final HashMap<String, RegistryObject<Item>> ITEM_MAP = new HashMap<>();

	static{

		registerItem("example_item", ItemSuppliers::simpleItem);
		registerItemWithModTab("iron_pickaxe",
			() -> createModPickaxeItem(Tiers.IRON,1,2.8F),
			"tailoredtools_tab"
		);

	}

}
