package camoweed.generators;

import com.mojang.nbt.tags.CompoundTag;
import net.minecraft.core.block.Block;
import net.minecraft.core.block.entity.TileEntity;
import net.minecraft.core.block.material.Material;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.util.helper.Side;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePosc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sunsetsatellite.catalyst.core.util.network.NetworkComponent;
import sunsetsatellite.catalyst.core.util.network.NetworkType;

public class BlockLogicConductive extends BlockLogicGeneratorBase implements NetworkComponent {
	public BlockLogicConductive(Block<?> block, Material material) {
		super(block, material);
		block.withEntity(TileEntityConductive::new);
	}
//todo placing a universal conduit crash game
	@Override
	public boolean onInteracted(@NotNull World world, @NotNull TilePosc tilePos, @NotNull Player player, @Nullable Side side, double xHit, double yHit) {
		if (!world.isClientSide) {
			TileEntity var10 = world.getTileEntity(tilePos);
			if (var10 instanceof TileEntityConductive wire) {
//				String energy = String.valueOf(wire.getEnergy());
//				String cap = String.valueOf(wire.getCapacity());
//				String maxR = String.valueOf(wire.getMaxReceive());
				String thruput = String.valueOf(wire.getMaxThroughput());
//				player.sendMessage(energy + " " + cap + " " + maxP + " " + maxR);
				player.sendMessage(thruput);
				//bat.generateEnergy(1);
			}
		}
		return true;
	}
@Override
	public NetworkType getType() {
		return NetworkType.CATALYST_ENERGY;
	}
}
