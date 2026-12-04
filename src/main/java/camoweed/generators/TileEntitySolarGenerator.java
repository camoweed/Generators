package camoweed.generators;

public class TileEntitySolarGenerator extends TileEntityGenerator {
	public TileEntitySolarGenerator() {
		capacity = 10;
}
	@Override
	public void tick() {
		super.tick();
		generateEnergy(2);
		//energy = this.getEnergy();
		//LOGGER.info(String.valueOf(energy));
	}
}
