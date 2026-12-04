package camoweed.generators;

import net.minecraft.core.block.Block;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.block.material.Materials;
import net.minecraft.core.block.tag.BlockTags;
import net.minecraft.core.sound.BlockSounds;
import turniplabs.halplibe.helper.BlockBuilder;
import turniplabs.halplibe.helper.creativeInventory.CreativeInventoryPlacement;

import static camoweed.generators.GeneratorsMod.MOD_ID;

public class GeneratorsBlocks {
	public static Block<?> CONDUCTIVE;
	public static Block<?> SOLAR;
	public static Block<?> KINETIC;
	public static Block<?> BATTERY;

	public static void afterBlockInit() {
		CONDUCTIVE = new BlockBuilder(MOD_ID)
			// you need to tell it where to go in the inventory
			.setCreativeInventoryPlacement(new CreativeInventoryPlacement.After(() -> Blocks.DIRT))
			.setTags(BlockTags.PLANTABLE_IN_JAR,BlockTags.MINEABLE_BY_HOE,BlockTags.INFINITE_BURN)
			.setBlockSound(BlockSounds.CRYSTAL)
			.build("conductive",15678, block -> new BlockLogicConductive(block, Materials.BASALT));
		SOLAR = new BlockBuilder(MOD_ID)
			.setCreativeInventoryPlacement(new CreativeInventoryPlacement.After(() -> Blocks.DIRT))
			.setTags(BlockTags.INFINITE_BURN)
			.setBlockSound(BlockSounds.CRYSTAL)
			.build("solar",15679, block -> new BlockLogicEnergyGenerator(block, Materials.BASALT));
		KINETIC = new BlockBuilder(MOD_ID)
			.setCreativeInventoryPlacement(new CreativeInventoryPlacement.After(() -> Blocks.DIRT))
			.setTags(BlockTags.INFINITE_BURN)
			.setBlockSound(BlockSounds.CRYSTAL)
			.build("kinetic",15680, block -> new BlockLogicKineticGenerator(block, Materials.BASALT));
		BATTERY = new BlockBuilder(MOD_ID)
			.setCreativeInventoryPlacement(new CreativeInventoryPlacement.After(() -> Blocks.DIRT))
			.setTags(BlockTags.INFINITE_BURN)
			.setBlockSound(BlockSounds.CRYSTAL)
			.build("battery",15681, block -> new BlockLogicBattery(block, Materials.BASALT));
	}
}
