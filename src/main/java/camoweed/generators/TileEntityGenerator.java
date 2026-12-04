package camoweed.generators;

import org.jetbrains.annotations.NotNull;
import sunsetsatellite.catalyst.Catalyst;
import sunsetsatellite.catalyst.core.util.Direction;
import sunsetsatellite.catalyst.energy.simple.impl.TileEntityEnergyGenerator;

public abstract class TileEntityGenerator extends TileEntityEnergyGenerator {
	@Override
	public boolean canReceive(@NotNull Direction dir) {
		return true;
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
