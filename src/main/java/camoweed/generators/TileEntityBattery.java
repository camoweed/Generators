package camoweed.generators;

import sunsetsatellite.catalyst.energy.simple.impl.TileEntityEnergyDevice;

public class TileEntityBattery extends TileEntityEnergyDevice {
	public TileEntityBattery() {
		capacity = 10000;
		maxProvide = 100;
		maxReceive = 1;
}
	@Override
	public void tick() {
		super.tick();
	}
}
