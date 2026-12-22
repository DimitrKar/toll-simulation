import java.util.Random;

/**
 * 
 * Poisson
 */
public class Poisson {

	private double l; //lamda of Poisson
	private Random random = new Random(); //The random variable

	/**
	 * Creates a Poisson process with the specified rate parameter.
	 *
	 * @param l rate parameter (lambda), expected number of events per unit time
	 * @throws IllegalStateException if l <= 0
	 */
	public Poisson(double l) { //Constructor
		if(l <= 0) {
			throw new IllegalStateException("Lamda should be positive double");
		}

		this.l = l;
	}

	/**
	 * Generates a random waiting time until the next event occurs.
	 *
	 * <p>Uses the inverse cumulative distribution function of the exponential distribution:
	 * {@code x = -ln(1 - P) / lambda}, where {@code P} is uniformly distributed in {@code [0, 1)}.
	 *
	 * @return waiting time until the next event (in the same time unit as lambda)
	 */
	public double waitTime() {
		double waitTime;
		double P = random.nextDouble(); //The random percentage of waiting time for next success

		/*
			F(x) = 1 - e^(-lx) <=> (F(x) = P)
			P = 1 - e^(-lx) <=>
			e^(-lx) = 1 - P <=>
			-lx = ln(1 - P) <=>
			x = -ln(1 - P)/l
		*/

		waitTime = - Math.log(1-P) / l; //The waiting time that corresponds to prcentage P

		return waitTime;
	}

	/**
	 * Updates the rate parameter (lambda).
	 *
	 * @param l new rate parameter, expected number of events per unit time
	 * @throws IllegalStateException if l <= 0
	 */
	public void setLamda(double l) {
		if(l <= 0) {
			throw new IllegalArgumentException("Lamda should be positive double");
		}

		this.l = l;
	}

	/**
	 * Returns the current rate parameter (lambda).
	 *
	 * @return current rate parameter
	 */
	public double getLamda() {
		return l;
	}
}
