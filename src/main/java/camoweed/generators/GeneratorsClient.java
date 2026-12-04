package camoweed.generators;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.render.block.model.BlockModelDispatcher;
import net.minecraft.client.render.block.model.generic.BlockModelGeneric;
import net.minecraft.client.render.texture.stitcher.AtlasStitcher;
import net.minecraft.client.render.texture.stitcher.TextureRegistry;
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
		dispatcher.addDispatch(new BlockModelGeneric<>(GeneratorsBlocks.CUSTOM_BLOCK,loadDataModel("generators:block/custom_block")));
		dispatcher.addDispatch(new BlockModelGeneric<>(GeneratorsBlocks.SOLAR,loadDataModel("generators:block/solar")));
		dispatcher.addDispatch(new BlockModelGeneric<>(GeneratorsBlocks.KINETIC,loadDataModel("generators:block/kinetic")));
	}

}
