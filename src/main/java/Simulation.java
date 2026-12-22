import java.util.Random;

/**
 * 
 * Simulation
 * 
 * Discrete-event simulator for a multi-booth toll system.
 */
public class Simulation {

	private CarGenerator cars;
	private TollBooth[] tollBooths;
	private int N;
	private double totalTime;
	private boolean randomBoothChoice;

	/**
	 * Initializes a toll booth system simulation instance.
	 *
	 * @param N number of toll booths
	 * @param constantTime per-booth constant service time component in seconds
	 * @param variableTime per-booth variable service time component in seconds
	 * @param lamdaCars car arrival rate in cars per minute
	 * @param totalTime virtual simulation horizon in seconds
	 * @param randomBoothChoice {@code true} to route cars randomly, {@code false} for shortest queue
	 */
	public Simulation(int N, double[] variableTime, double[] constantTime, boolean randomBoothChoice, double lamdaCars, double totalTime) {
		this.N = N;
		tollBooths = new TollBooth[N];
		for(int i = 0; i < N; i++){
			tollBooths[i] = new TollBooth(constantTime[i], variableTime[i], totalTime);
		}
		cars = new CarGenerator(lamdaCars);
		this.totalTime = totalTime;
		this.randomBoothChoice = randomBoothChoice;
	}

	/**
	 * Executes the event-driven simulation until totalTime and prints summary metrics.
	 *
	 * <p>If event insertion fails with {@link IllegalStateException}, prints an instability
	 * notice and stops early instead of completing the horizon.
	 */
	public double runSimulation() {

		double totalTimeWaiting = 0;
		int carsTotal = 0;

		double time = 0;
		PriorityQueue serviceTimes = new PriorityQueue();

		double nextCarArrival = time + cars.getNextCar();

		time = nextCarArrival;
		carsTotal++;
		int tollBoothChoice;
		tollBoothChoice = (randomBoothChoice) ? ChooseTameioRandom() : ChooseTameio();

		double serviceTime = time + tollBooths[tollBoothChoice].getServiceTime();
		serviceTimes.add(serviceTime, tollBoothChoice, time);
		tollBooths[tollBoothChoice].addCar(time);

		nextCarArrival = time + cars.getNextCar();
		int serviceTollBooth;

		while(time < totalTime) { //the amount of virtual time our simulation will run
			Triplet<Double, Integer, Double> top = serviceTimes.getTop();
			if(nextCarArrival < top.first()) {
				time = nextCarArrival;
				carsTotal++;
				tollBoothChoice = (randomBoothChoice) ? ChooseTameioRandom() : ChooseTameio();

				try {
					tollBooths[tollBoothChoice].addCar(time);
				} catch (IllegalStateException e) {
					System.out.println("RESULTS");
					System.out.println("The simulation doesn't reach steady state; the queues blow up / grow unbounded.");
					return -1;
				}

				if(tollBooths[tollBoothChoice].getQueue() == 1) {
					serviceTime = time + tollBooths[tollBoothChoice].getServiceTime();
					try {
						serviceTimes.add(serviceTime, tollBoothChoice, time);
					} catch (IllegalStateException e) {
						System.out.println("RESULTS");
						System.out.println("The simulation doesn't reach steady state; the queues blow up / grow unbounded.");
						return -1;
					}
				}

				nextCarArrival = time + cars.getNextCar();
			}
			else {
				time = top.first();
				serviceTollBooth = top.second();
				serviceTimes.pop();

				totalTimeWaiting += tollBooths[serviceTollBooth].removeCar(time);

				if(tollBooths[serviceTollBooth].getQueue() > 0) {
					serviceTime = time + tollBooths[serviceTollBooth].getServiceTime();
					try {
						serviceTimes.add(serviceTime, serviceTollBooth, time);
					} catch (IllegalStateException e) {
						System.out.println("RESULTS");
						System.out.println("The simulation doesn't reach steady state; the queues blow up / grow unbounded.");
						return -1;
					}
				}
			}

		}

		System.out.println("RESULTS");

		for(int i = 0; i < N; i++) {
			System.out.println("Toll booth " + i + " : " + tollBooths[i].getAverageQueue() + " cars on average");
		}

		System.out.println("Average Time In System : " + totalTimeWaiting/carsTotal + " seconds");
		System.out.println();

		return totalTimeWaiting/carsTotal;
	}

	private int ChooseTameio() {
		int min = Integer.MAX_VALUE;
		int counter = 0;
		int[] minTollBooth = new int[N];

		for(int i = 0; i < N; i++){
			if(tollBooths[i].getQueue() < min) {
				min = tollBooths[i].getQueue();
				counter = 1;
				minTollBooth[0] = i;
			}
			else if(tollBooths[i].getQueue() == min) {
				minTollBooth[counter] = i;
				counter++;
			}
		}

		if(counter > 1) {
			Random random = new Random();
			int tameio = random.nextInt(counter);
			return minTollBooth[tameio];
		}

		return minTollBooth[0];
	}

	private int ChooseTameioRandom( ){
		Random random = new Random();
		int tollBooth = random.nextInt(N);
		return tollBooth;
	}
}

