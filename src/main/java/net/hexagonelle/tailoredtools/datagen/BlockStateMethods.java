package net.hexagonelle.tailoredtools.datagen;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.core.Direction;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.WallSide;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.IGeneratedBlockState;
import net.minecraftforge.client.model.generators.VariantBlockStateBuilder;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.VisibleForTesting;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;


public class BlockStateMethods implements DataProvider {

	private static final Logger LOGGER = LogManager.getLogger();
	private static final Gson GSON = (new GsonBuilder()).setPrettyPrinting().disableHtmlEscaping().create();
	@VisibleForTesting
	protected final Map<Block, IGeneratedBlockState> registeredBlocks = new LinkedHashMap<>();
	private final PackOutput output;
	private final String modid;
	private static final int DEFAULT_ANGLE_OFFSET = 180;
	public static final ImmutableMap<Direction, Property<WallSide>> WALL_PROPS;

	public ResourceLocation modLoc(String name){
		return new ResourceLocation(this.modid, name);
	}

	public VariantBlockStateBuilder getVariantBuilder(Block b) {
		if (this.registeredBlocks.containsKey(b)) {
			IGeneratedBlockState old = (IGeneratedBlockState)this.registeredBlocks.get(b);
			Preconditions.checkState(old instanceof VariantBlockStateBuilder);
			return (VariantBlockStateBuilder)old;
		} else {
			VariantBlockStateBuilder ret = new VariantBlockStateBuilder(b);
			this.registeredBlocks.put(b, ret);
			return ret;
		}
	}

	public void simpleBlock(Block block, ConfiguredModel... models) {
		this.getVariantBuilder(block).partialState().setModels(models);
	}


	@Override
	public CompletableFuture<?> run(CachedOutput cachedOutput) {
		return null;
	}

	@Override
	public String getName() {
		return "";
	}
}
