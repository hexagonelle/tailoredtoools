package net.hexagonelle.tailoredtools.creativetabs;

import net.hexagonelle.tailoredtools.items.ItemRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;

import static net.hexagonelle.tailoredtools.Constants.*;
import static net.hexagonelle.tailoredtools.creativetabs.CreativeTabRegisterMethods.*;

public class CreativeTabRegistry {

	// Creates the register that holds the items
	public static final DeferredRegister<CreativeModeTab> CREATIVETABS =
		DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

	public static void register(IEventBus eventBus){
		CREATIVETABS.register(eventBus);
	}

	// Creates a hashmap so that we can refer to a RegistryObject by a string
	public static final HashMap<String, RegistryObject<CreativeModeTab>> CREATIVETAB_MAP = new HashMap<>();

	// Map for items and their corresponding mod creative tabs
	public static final HashMap<RegistryObject<Item>,String> ITEM_MODTAB_MAP = new HashMap<>();
	// Map for items and their corresponding vanilla creative tabs
	public static final HashMap<RegistryObject<Item>,CreativeModeTab> ITEM_VANILLATAB_MAP = new HashMap<>();

	static {
		registerCreativeTab(
			"animal_sluices_tab",
			() -> CreativeTabSuppliers.createCreativeTab(
				"animal_sluices_tab",
				ItemRegistry.ITEM_MAP.get("example_item")
			)
		);
	}

}
