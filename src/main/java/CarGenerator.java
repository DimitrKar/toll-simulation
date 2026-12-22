/**
 * Generates inter-arrival times for incoming cars using a Poisson arrival process.
 */
public class CarGenerator {

	private Poisson poisson;

	/**
	 * Creates a car generator with the given arrival rate.
	 *
	 * @param l arrival rate in cars per minute
	 */
	public CarGenerator(double l) {
		poisson = new Poisson(l);
	}

	/**
	 * Updates the arrival rate of the underlying Poisson process.
	 *
	 * @param l new arrival rate in cars per minute
	 */
	public void setLamda(double l) {
		poisson.setLamda(l);
	}

	/**
	 * Returns the current arrival rate.
	 *
	 * @return arrival rate in cars per minute
	 */
	public double getLamda() {
		return poisson.getLamda();
	}

	/**
	 * Computes the wait time until the next car arrival.
	 *
	 * @return inter-arrival time in seconds
	 */
	public double getNextCar() {
		return poisson.waitTime() * 60; //seconds
	}
}
