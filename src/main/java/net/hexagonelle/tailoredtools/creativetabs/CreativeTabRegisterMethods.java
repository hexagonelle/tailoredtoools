package net.hexagonelle.tailoredtools.creativetabs;

import net.minecraft.world.item.CreativeModeTab;

import java.util.function.Supplier;

import static net.hexagonelle.tailoredtools.creativetabs.CreativeTabRegistry.*;

public class CreativeTabRegisterMethods {

	// registers an item and places the corresponding RegistryObject in the HashMap by itemId
	public static void registerCreativeTab(
		String creativeTabId,
		Supplier<CreativeModeTab> creativeTabSupplier
	){
		CREATIVETAB_MAP.put(creativeTabId, CREATIVETABS.register(creativeTabId,creativeTabSupplier));
	}

}
