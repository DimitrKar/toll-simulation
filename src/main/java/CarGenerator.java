public class CarGenerator {

	private Poisson poisson;

	public CarGenerator(double l) {
		poisson = new Poisson(l);
	}

	public void setLamda(double l) {
		poisson.setLamda(l);
	}

	public double getLamda() {
		return poisson.getLamda();
	}

	public double getNextCar() {
		return poisson.waitTime() * 60; //seconds
	}
}
