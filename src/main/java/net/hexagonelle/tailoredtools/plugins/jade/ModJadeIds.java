package net.hexagonelle.tailoredtools.plugins.jade;

import net.minecraft.resources.ResourceLocation;

import static net.hexagonelle.tailoredtools.Constants.*;

public interface ModJadeIds {

	ResourceLocation TOOLTIP_VARIABLE_NAME =
		RESOURCE_LOCATION("flowering_leaves_progress");

	@SuppressWarnings("deprecated")
	static ResourceLocation RESOURCE_LOCATION(String path) {
		return new ResourceLocation(MODID, path);
	}

}
