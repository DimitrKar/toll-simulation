import java.util.Random;

public class Poisson {

	private double l; //lamda of Poisson
	private Random random = new Random(); //The random variable

	public Poisson(double l) {
		if(l <= 0) {
			throw new IllegalArgumentException("Lamda should be positive double");
		}

		this.l = l;
	}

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

		waitTime = - Math.log(1-P) / l; //The waiting time that corresponds to percentage P

		return waitTime;
	}

	public void setLamda(double l) {
		if(l <= 0) {
			throw new IllegalArgumentException("Lamda should be positive double");
		}

		this.l = l;
	}

	public double getLamda() {
		return l;
	}
}
