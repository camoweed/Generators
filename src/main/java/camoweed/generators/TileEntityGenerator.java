package camoweed.generators;

import org.jetbrains.annotations.NotNull;
import sunsetsatellite.catalyst.Catalyst;
import sunsetsatellite.catalyst.core.util.Direction;

public abstract class TileEntityGenerator extends  TileEntityGeneratorBase {
	@Override
	public boolean canReceive(@NotNull Direction dir) {
		return false;
	}

	@Override
	public boolean canProvide(@NotNull Direction dir) {
		return true;
	}

	@Override
	public long receiveEnergy(@NotNull Direction dir, long energy) {
		return 0;
	}

	public void generateEnergy(long generated) {
		long energyGenerated = Catalyst.multiMin(generated, maxReceive, getCapacityRemaining());
		internalChangeEnergy(energyGenerated);
	}

}
