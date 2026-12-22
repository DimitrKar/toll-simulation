/**
 * Array-backed min-heap priority queue storing simulation events ordered by timestamp.
 *
 */

public class PriorityQueue {

	final int MAX_N = 1000;
	private double[] times = new double[MAX_N];
	private int[] tollBooths = new int[MAX_N];
	private double[] arrivalTimes = new double[MAX_N];
	private int nextIndex;

	/**
	 * Initializes an empty priority queue and fills backing arrays with sentinel max values.
	 */
	public PriorityQueue() {
		nextIndex = 0;
		for(int i = 0; i < MAX_N; i++) {
			times[i] = Double.MAX_VALUE;
			tollBooths[i] = Integer.MAX_VALUE;
			arrivalTimes[i] = Double.MAX_VALUE;
		}
	}

	public void swap(int a, int b) {
		double tempDouble;
		int tempInt;

		tempDouble = arrivalTimes[a];
		arrivalTimes[a] = arrivalTimes[b];
		arrivalTimes[b] = tempDouble;

		tempDouble = times[a];
		times[a] = times[b];
		times[b] = tempDouble;

		tempInt = tollBooths[a];
		tollBooths[a] = tollBooths[b];
		tollBooths[b] = tempInt;
	}

	/**
	 * Inserts a new event into the min-heap and restores heap order via sift-up.
	 *
	 * @throws IllegalStateException if the queue has reached MAX_N capacity
	 */
	public void add(double time, int tollBoothIndex, double arrivalTime) {
		if(nextIndex == MAX_N) {
			throw new IllegalStateException("The queue is full");
		}

		int index = nextIndex++;
		times[index] = time;
		tollBooths[index] = tollBoothIndex;
		arrivalTimes[index] = arrivalTime;

		while(times[(index-1)/2] > times[index]){
			swap((index-1)/2, index);
			index = (index-1)/2;
		}
	}

	/**
	 * Removes the minimum-timestamp event from the root and restores heap order via sift-down.
	 *
	 * @throws IllegalStateException if the queue is empty
	 */
	public void pop() {
		if(nextIndex == 0) {
			throw new IllegalStateException("The queue is empty");
		}

		int index = 0;
		nextIndex--;

		swap(index, nextIndex);

		times[nextIndex] = Double.MAX_VALUE;
		tollBooths[nextIndex] = Integer.MAX_VALUE;
		arrivalTimes[nextIndex] = Double.MAX_VALUE;

		while(Math.min(times[index*2+1], times[index*2+2]) < times[index]) {
			if(times[index*2+1] < times[index*2+2]){
				swap(index*2+1, index);
				index = index*2+1;
			}
			else{
				swap(index*2+2, index);
				index = index*2+2;
			}
		}
	}

	public Triplet<Double, Integer, Double> getTop() {
		return new Triplet<Double, Integer, Double>(times[0], tollBooths[0], arrivalTimes[0]);
	}
}
