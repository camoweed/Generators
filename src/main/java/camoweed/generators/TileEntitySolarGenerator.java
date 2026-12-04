package camoweed.generators;

public class TileEntitySolarGenerator extends TileEntityGenerator {
	public TileEntitySolarGenerator() {
		capacity = 10;
		maxProvide = 2;
		maxReceive = 2;
}
	@Override
	public void tick() {
		super.tick();
		if(!worldObj.canLoadedBlockSeeSky(tilePos)) generateEnergy(1);
	}
}
