package camoweed.generators;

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

public class BlockLogicKineticGenerator extends BlockLogicGeneratorBase implements NetworkComponent {
	public BlockLogicKineticGenerator(Block<?> block, Material material) {
		super(block, material);
		block.withEntity(TileEntityKineticGenerator::new);
	}

	@Override
	public boolean onInteracted(@NotNull World world, @NotNull TilePosc tilePos, @NotNull Player player, @Nullable Side side, double xHit, double yHit) {
		if (!world.isClientSide) {
			TileEntity var10 = world.getTileEntity(tilePos);
			if (var10 instanceof TileEntityKineticGenerator crank) {
//				String energy = String.valueOf(crank.getEnergy());
//				String cap = String.valueOf(crank.getCapacity());
//				String maxR = String.valueOf(crank.getMaxReceive());
//				String maxP = String.valueOf(crank.getMaxProvide());
				//player.sendMessage(energy + " " + cap + " " + maxP + " " + maxR);
				crank.generateEnergy(1);
			}
		}
		return true;
	}
@Override
	public NetworkType getType() {
		return NetworkType.CATALYST_ENERGY;
	}
}
