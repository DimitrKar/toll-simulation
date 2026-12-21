public class Tameio {

	private double l; //cars per second
	private double constantTime;
	private double variableTime;
	private Poisson poisson;
	private int queue;
	private double lastTime;
	private double averageQueue;
	private double totalTime;

	Queue<Double> allArrivalTimes = new Queue<>();

	public Tameio(double constantTime, double variableTime, double synolikosXronos) {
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
		this.totalTime = synolikosXronos;
	}

	public void setLamda(double l) {
		this.l = l;
		poisson.setLamda(l);
	}

	public double getLamda() {
		return l;
	}

	public double getServiceTime() {
		return constantTime + poisson.waitTime()*60; //seconds
	}

	public int getQueue() {
		return queue;
	}

	public void addCar(double time) {
		allArrivalTimes.push(time);
		averageQueue += (time - lastTime)/totalTime * queue;
		queue++;
		lastTime = time;
	}

	public double removeCar(double time) {
		double waitTime = time - allArrivalTimes.front();
		allArrivalTimes.pop();
		averageQueue += (time - lastTime)/totalTime * queue;
		queue--;
		lastTime = time;
		return waitTime;
	}

	public double getAverageQueue() {
		return averageQueue;
	}

}