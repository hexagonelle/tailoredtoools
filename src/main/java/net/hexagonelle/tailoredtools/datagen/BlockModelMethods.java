package net.hexagonelle.tailoredtools.datagen;

import net.minecraft.core.Direction;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraftforge.client.model.generators.BlockModelProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.VariantBlockStateBuilder;
import net.minecraftforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

import static net.hexagonelle.tailoredtools.Constants.*;

public class BlockModelMethods {

	private static PackOutput output;
	private static ExistingFileHelper exFileHelper;


	public static void setPackOutput(PackOutput packOutput){
		output = packOutput;
	}
	public static void setExFileHelper(ExistingFileHelper existingFileHelper){
		exFileHelper = existingFileHelper;
	}

	private BlockModelProvider blockModels(){
		return new BlockModelProvider(output, MODID, exFileHelper){
			public CompletableFuture<?> run(CachedOutput cache) {
				return CompletableFuture.allOf();
			}
			protected void registerModels() {}
		};
	}

	public ResourceLocation blockTexture(String blockId) {
		return new ResourceLocation(MODID, "block/" + blockId);
	}

	public ModelFile cubeAll(String blockId) {
		return blockModels().cubeAll(blockId, this.blockTexture(blockId));
	}

	public ModelFile stairsTopBottom(String stairsMaterial, ResourceLocation texture){
		String stairsId =  stairsMaterial + "_stairs";
		return blockModels().stairs(stairsId, texture, texture, texture);
	}

	public ModelFile stairsInner(String stairsMaterial, ResourceLocation texture){
		String stairsId =  stairsMaterial + "_stairs";
		return blockModels().stairsInner(stairsId + "_inner", texture, texture, texture);
	}

	public ModelFile stairsOuter(String stairsMaterial, ResourceLocation texture){
		String stairsId =  stairsMaterial + "_stairs";
		return blockModels().stairsOuter(stairsId + "_outer", texture, texture, texture);
	}

	public void axisBlock(RotatedPillarBlock block, ModelFile vertical, ModelFile horizontal) {
		((VariantBlockStateBuilder)(
			(VariantBlockStateBuilder)this.getVariantBuilder(block)
				.partialState()
				.with(RotatedPillarBlock.AXIS, Direction.Axis.Y)
				.modelForState()
				.modelFile(vertical).addModel()
		).partialState()
			.with(RotatedPillarBlock.AXIS, Direction.Axis.Z)
			.modelForState()
			.modelFile(horizontal)
			.rotationX(90)
			.addModel())
			.partialState()
			.with(RotatedPillarBlock.AXIS, Direction.Axis.X)
			.modelForState()
			.modelFile(horizontal)
			.rotationX(90)
			.rotationY(90)
			.addModel();
	}

}
