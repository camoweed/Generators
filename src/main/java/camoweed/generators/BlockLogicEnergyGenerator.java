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

public class BlockLogicEnergyGenerator extends BlockLogicGeneratorBase implements NetworkComponent {
	public BlockLogicEnergyGenerator(Block<?> block, Material material) {
		super(block, material);
		block.withEntity(TileEntitySolarGenerator::new);
	}

	@Override
	public boolean onInteracted(@NotNull World world, @NotNull TilePosc tilePos, @NotNull Player player, @Nullable Side side, double xHit, double yHit) {
		if (!world.isClientSide) {
			TileEntity var10 = world.getTileEntity(tilePos);
			if (var10 instanceof TileEntitySolarGenerator solar) {
				String energy = String.valueOf(solar.getEnergy());
				String cap = String.valueOf(solar.getCapacity());
				String maxR = String.valueOf(solar.getMaxReceive());
				String maxP = String.valueOf(solar.getMaxProvide());
				player.sendMessage("§0§3§p⚡§r" + energy + " §0§8§p⏻§r" + cap + " §0§b§p↓§r" + maxR + " §0§1§p↑§r" + maxP );
				//solar.generateEnergy(2);
			}
		}
		return true;
	}
@Override
	public NetworkType getType() {
		return NetworkType.CATALYST_ENERGY;
	}
}
