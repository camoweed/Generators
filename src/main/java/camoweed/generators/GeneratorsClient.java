package camoweed.generators;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.render.block.model.BlockModelDispatcher;
import net.minecraft.client.render.block.model.generic.BlockModelGeneric;
import net.minecraft.client.render.texture.stitcher.AtlasStitcher;
import net.minecraft.client.render.texture.stitcher.TextureRegistry;
import net.minecraft.core.util.helper.Side;
import turniplabs.halplibe.event.defs.ClientEvents;
import turniplabs.halplibe.helper.TextureHelper;
import turniplabs.halplibe.util.dependency.Key;

import static camoweed.generators.GeneratorsMod.MOD_ID;
import static net.minecraft.client.render.block.model.BlockModelDispatcher.loadDataModel;

public class GeneratorsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientEvents.BEFORE_CLIENT_START.listen(Key.of(MOD_ID), GeneratorsClient::beforeClientStart);
		ClientEvents.BLOCK_MODEL_RELOAD.listen(Key.of(MOD_ID), GeneratorsClient::initBlockModels);
	}
	public static void beforeClientStart() {
		GeneratorsClient.registerTextures();
	}
	public static void registerTextures() {
		for (final AtlasStitcher stitcher : TextureRegistry.stitcherMap.values()) {
			TextureHelper.initializeAllFiles(MOD_ID, stitcher, true);
		}
	}

	public static void initBlockModels(BlockModelDispatcher dispatcher) {
		final Side[] S_TB = {Side.TOP, Side.BOTTOM};
		dispatcher.addDispatch(new BlockModelGeneric<>(GeneratorsBlocks.CONDUCTIVE,loadDataModel("generators:block/custom_block")));
		dispatcher.addDispatch(new BlockModelGeneric<>(GeneratorsBlocks.SOLAR,loadDataModel("generators:block/solar")));
		dispatcher.addDispatch(new BlockModelGeneric<>(GeneratorsBlocks.KINETIC,loadDataModel("generators:block/kinetic")));
		dispatcher.addDispatch(new BlockModelBattery<>(GeneratorsBlocks.BATTERY)
			.setTex(MOD_ID + ":block/battery_top", Side.SOUTH, Side.WEST, Side.EAST)
			.setTex(MOD_ID + ":block/battery_top", Side.NORTH)
			.setTex(MOD_ID + ":block/battery_top", S_TB)
		);
		//dispatcher.addDispatch(new BlockModelBattery<>(GeneratorsBlocks.BATTERY,loadDataModel("generators:block/battery")));
	}

}
