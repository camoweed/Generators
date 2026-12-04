package camoweed.generators;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.block.entity.TileEntityDispatcher;
import net.minecraft.core.util.collection.NamespaceID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import turniplabs.halplibe.HalpLibe;
import turniplabs.halplibe.event.defs.CommonEvents;
import turniplabs.halplibe.util.dependency.Key;

public class GeneratorsMod implements ModInitializer {
	public static final String MOD_ID = HalpLibe.registerMod("generators", true);
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		CommonEvents.BEFORE_GAME_START.listen(Key.of(MOD_ID), this::beforeGameStart);
		CommonEvents.AFTER_GAME_START.listen(Key.of(MOD_ID), this::afterGameStart);
		CommonEvents.AFTER_BLOCK_INIT.listen(Key.of(MOD_ID), GeneratorsBlocks::afterBlockInit);
		//CommonEvents.RECIPES_READY.listen(Key.of(MOD_ID), ExampleRecipes::initializeRecipes);
		TileEntityDispatcher.addMapping(TileEntityConductive.class, id("conductive"));
		TileEntityDispatcher.addMapping(TileEntitySolarGenerator.class, id("solar"));
		TileEntityDispatcher.addMapping(TileEntityKineticGenerator.class, id("kinetic"));
		TileEntityDispatcher.addMapping(TileEntityBattery.class, id("battery"));
		LOGGER.info("Generators initialized.");
	}

	public void beforeGameStart() {
	}

	public void afterGameStart() {

	}
	public static NamespaceID id(String id) {
		return NamespaceID.fromPool(MOD_ID, id);
	}
}
