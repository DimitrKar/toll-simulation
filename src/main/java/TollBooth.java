/**
 * Models a single toll booth with constant and Poisson-distributed variable service times.
 *
 * <p>Tracks queued vehicles via an arrival-timestamp {@link Queue} and accumulates the
 * time-weighted average queue length over {@code totalTime}.
 */
public class TollBooth {

	private double l; //cars per second
	private double constantTime;
	private double variableTime;
	private Poisson poisson;
	private int queue;
	private double lastTime;
	private double averageQueue;
	private double totalTime;

	Queue<Double> allArrivalTimes = new Queue<>();

	/**
	 * Initializes a toll booth with its service time parameters and simulation horizon.
	 *
	 * <p>When {@code variableTime} is {@code 0}, the internal rate parameter is set to
	 * {@link Double#MAX_VALUE}; otherwise it is derived as {@code 60 / variableTime}.
	 *
	 * @param constantTime fixed service time component in seconds
	 * @param variableTime mean variable service time scale in seconds (used to derive rate)
	 * @param totalTime total simulation horizon in seconds for time-weighted averaging
	 */
	public TollBooth(double constantTime, double variableTime, double totalTime) {
		this.constantTime = constantTime;
		this.variableTime = variableTime;
		if(this.variableTime == 0) {
			l = Double.MAX_VALUE;
		} else {
			l = 60/this.variableTime;
		}
		poisson = new Poisson(l);
		queue = 0;
		lastTime = 0;
		averageQueue = 0;
		this.totalTime = totalTime;
	}

	/**
	 * Updates the service rate parameter on both the booth and its {@link Poisson} generator.
	 *
	 * @param l new rate parameter (matches the unit expected by {@link Poisson})
	 */
	public void setLamda(double l) {
		this.l = l;
		poisson.setLamda(l);
	}

	/**
	 * Returns the current rate parameter configured for this booth.
	 *
	 * @return rate parameter
	 */
	public double getLamda() {
		return l;
	}

	/**
	 * Computes the service duration for a single vehicle.
	 *
	 * @return total service time in seconds ({@code constantTime + poisson.waitTime() * 60})
	 */
	public double getServiceTime() {
		return constantTime + poisson.waitTime()*60; //seconds
	}

	/**
	 * Returns the current number of vehicles in the booth (waiting or in service).
	 *
	 * @return current queue count
	 */
	public int getQueue() {
		return queue;
	}

	/**
	 * Records a vehicle arrival at {@code time} and updates the time-weighted queue average.
	 *
	 * @param time simulation timestamp of the arrival in seconds
	 */
	public void addCar(double time) {
		allArrivalTimes.push(time);
		averageQueue += (time - lastTime)/totalTime * queue;
		queue++;
		lastTime = time;
	}

	/**
	 * Removes the oldest vehicle at {@code time}, updates the queue average, and returns its wait.
	 *
	 * @param time simulation timestamp of departure in seconds
	 * @return elapsed time since the vehicle arrived in seconds
	 */
	public double removeCar(double time) {
		double waitTime = time - allArrivalTimes.front();
		allArrivalTimes.pop();
		averageQueue += (time - lastTime)/totalTime * queue;
		queue--;
		lastTime = time;
		return waitTime;
	}

	/**
	 * Returns the accumulated time-weighted average queue length.
	 *
	 * @return average number of vehicles in the booth
	 */
	public double getAverageQueue() {
		return averageQueue;
	}

}