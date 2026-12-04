package camoweed.generators;

import net.minecraft.client.render.block.model.BlockModelHorizontalRotation;
import net.minecraft.client.render.texture.stitcher.IconCoordinate;
import net.minecraft.client.render.texture.stitcher.TextureRegistry;
import net.minecraft.core.block.Block;
import net.minecraft.core.block.BlockLogic;
import net.minecraft.core.util.helper.Side;
import net.minecraft.core.world.WorldSource;
import net.minecraft.core.world.pos.TilePosc;
import org.jetbrains.annotations.NotNull;

import static camoweed.generators.GeneratorsMod.MOD_ID;

public class BlockModelBattery<T extends BlockLogic> extends BlockModelHorizontalRotation<T> {
	private static final IconCoordinate icon_front = TextureRegistry.getTexture(MOD_ID + ":block/battery_top");
	private static final IconCoordinate icon_front_active = TextureRegistry.getTexture(MOD_ID + ":block/battery");
	public BlockModelBattery(Block block) {
		super(block);
	}
	@Override
	public IconCoordinate getBlockTexture(@NotNull WorldSource source, @NotNull TilePosc tilePos, @NotNull Side side) {
		IconCoordinate iconCoordinate = super.getBlockTexture(source, tilePos, side);
		TileEntityBattery battery = (TileEntityBattery) source.getTileEntity(tilePos);
		if (battery != null && battery.getEnergy() >= 100 && iconCoordinate == icon_front){
			iconCoordinate = icon_front_active;
		}
		return iconCoordinate;
	}
}
