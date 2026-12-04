package camoweed.generators;

import com.mojang.nbt.tags.CompoundTag;
import org.jetbrains.annotations.NotNull;
import sunsetsatellite.catalyst.energy.simple.impl.TileEntityEnergyConductor;

public class TileEntityConductive extends TileEntityEnergyConductor {
	TileEntityConductive() {
		throughput = 150;
	}
	@Override
	public void readAdditionalData(@NotNull CompoundTag compoundTag) {

	}

	@Override
	public void writeAdditionalData(@NotNull CompoundTag compoundTag) {

	}
}
