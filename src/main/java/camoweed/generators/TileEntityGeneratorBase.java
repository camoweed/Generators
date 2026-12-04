package camoweed.generators;

import com.mojang.nbt.tags.CompoundTag;
import sunsetsatellite.catalyst.core.util.Direction;
import sunsetsatellite.catalyst.core.util.network.Network;
import sunsetsatellite.catalyst.core.util.network.NetworkManager;
import sunsetsatellite.catalyst.core.util.network.NetworkType;
import sunsetsatellite.catalyst.core.util.vector.Vec3i;
import sunsetsatellite.catalyst.energy.simple.impl.TileEntityEnergyConductor;
import sunsetsatellite.catalyst.energy.simple.impl.TileEntityEnergyGenerator;

public class TileEntityGeneratorBase extends TileEntityEnergyGenerator {

	@Override
	public void writeAdditionalData(CompoundTag tag) {
		super.writeAdditionalData(tag);
		tag.putLong("energy", energy);
		tag.putLong("capacity", capacity);
		tag.putLong("maxReceive", maxReceive);
		tag.putLong("maxProvide", maxProvide);
	}

	@Override
	public void readAdditionalData(CompoundTag tag) {
		super.readAdditionalData(tag);
		energy = tag.getLong("energy");
		capacity = tag.getLong("capacity");
		maxReceive = tag.getLong("maxReceive");
		maxProvide = tag.getLong("maxProvide");
	}

	protected long energy = 0;
	protected long capacity = 0;

	protected long maxReceive = 0;
	protected long maxProvide = 0;

	//IEnergyContainer
	@Override
	public long getEnergy() {
		return energy;
	}

	@Override
	public long getCapacity() {
		return capacity;
	}

	@Override
	public long getMaxReceive() {
		return maxReceive;
	}

	@Override
	public long getMaxProvide() {
		return maxProvide;
	}

	@Override
	public long internalChangeEnergy(long difference) {
		energy += difference;
		return difference;
	}
	public Network energyNet;
	@Override
	public NetworkType getType() {
		return NetworkType.CATALYST_ENERGY;
	}
	@Override
	public boolean isConnected(Direction direction) {
		return direction.getTileEntity(worldObj, this) instanceof TileEntityEnergyConductor;
	}
	@Override
	public void tick() {
		super.tick();
		energyNet = NetworkManager.getNet(worldObj, new Vec3i(tilePos));
	}
}
