package net.hexagonelle.tailoredtools.plugins.jade;

//public enum ExampleProvider implements IBlockComponentProvider {
//	INSTANCE;
//
//	@Override
//	public void appendTooltip(
//		ITooltip tooltip,
//		BlockAccessor accessor,
//		IPluginConfig config
//	){
//			BlockState state = accessor.getBlockState();
//			Block block = state.getBlock();
//
//			if (block instanceof ExampleCustomBlock blockVariable) {
//				addMaturityTooltip(tooltip, blockVariable.getAge(state) / (float) blockVariable.getMaxAge());
//		}
//	}
//
//	private static void addMaturityTooltip(ITooltip tooltip, float growthValue) {
//		MutableComponent component;
//		if (growthValue < 1) {
//			component = IThemeHelper.get().info(String.format("%.0f%%", growthValue * 100));
//		} else {
//			component = IThemeHelper.get().success(Component.translatable("tooltip.jade.crop_mature"));
//		}
//		tooltip.add(Component.translatable("tooltip.jade.crop_growth", component));
//	}
//
//	@Override
//	public ResourceLocation getUid() {
//		return ModJadeIds.TOOLTIP_VARIABLE_NAME;
//	}
//
//}