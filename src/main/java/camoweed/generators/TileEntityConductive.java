package camoweed.generators;

import com.mojang.nbt.tags.CompoundTag;
import org.jetbrains.annotations.NotNull;
import sunsetsatellite.catalyst.energy.simple.impl.TileEntityEnergyConductor;

public class TileEntityConductive extends TileEntityEnergyConductor {
	private long thru = 100;
	public TileEntityConductive() {
		throughput = thru;
	}
	@Override
	public void readAdditionalData(@NotNull CompoundTag compoundTag) {
		this.thru = compoundTag.getLong("throughput");
	}
	@Override
	public void writeAdditionalData(@NotNull CompoundTag compoundTag) {
		compoundTag.putLong("throughput", thru);
	}

}
