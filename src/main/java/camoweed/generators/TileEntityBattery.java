package camoweed.generators;

import org.jetbrains.annotations.NotNull;
import sunsetsatellite.catalyst.core.util.Direction;
import sunsetsatellite.catalyst.energy.simple.impl.TileEntityEnergyDevice;

public class TileEntityBattery extends TileEntityEnergyDevice {
	public TileEntityBattery() {
		capacity = 10000;
		maxProvide = 100;
		maxReceive = 1;
}
	@Override
	public boolean canProvide(@NotNull Direction dir) {
		return true;
	}
	@Override
	public void tick() {
		super.tick();
	}
}
