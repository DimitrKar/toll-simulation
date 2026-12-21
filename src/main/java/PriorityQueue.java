public class PriorityQueue {

	final int MAX_N = 1000;
	private double[] times = new double[MAX_N];
	private int[] tameia = new int[MAX_N];
	private double[] arrivalTimes = new double[MAX_N];
	private int nextIndex;

	public PriorityQueue() {
		nextIndex = 0;
		for(int i = 0; i < MAX_N; i++) {
			times[i] = Double.MAX_VALUE;
			tameia[i] = Integer.MAX_VALUE;
			arrivalTimes[i] = Double.MAX_VALUE;
		}
	}

	public void change(int a, int b) {
		double tempDouble;
		int tempInt;

		tempDouble = arrivalTimes[a];
		arrivalTimes[a] = arrivalTimes[b];
		arrivalTimes[b] = tempDouble;

		tempDouble = times[a];
		times[a] = times[b];
		times[b] = tempDouble;

		tempInt = tameia[a];
		tameia[a] = tameia[b];
		tameia[b] = tempInt;
	}

	public void add(double time, int tameioIndex, double arrivalTime) {
		int index = nextIndex++;
		times[index] = time;
		tameia[index] = tameioIndex;
		arrivalTimes[index] = arrivalTime;

		while(times[(index-1)/2] > times[index]){
			change((index-1)/2, index);
			index = (index-1)/2;
		}
	}

	public void pop() {
		int index = 0;
		nextIndex--;

		change(index, nextIndex);

		times[nextIndex] = Double.MAX_VALUE;
		tameia[nextIndex] = Integer.MAX_VALUE;
		arrivalTimes[nextIndex] = Double.MAX_VALUE;

		while(Math.min(times[index*2+1], times[index*2+2]) < times[index]) {
			if(times[index*2+1] < times[index*2+2]){
				change(index*2+1, index);
				index = index*2+1;
			}
			else{
				change(index*2+2, index);
				index = index*2+2;
			}
		}
	}

	public double getTopTime() {
		return times[0];
	}

	public int getTopTameio() {
		return tameia[0];
	}

	public double getTopArrivalTime() {
		return arrivalTimes[0];
	}

	public Triplet<Double, Integer, Double> getTop() {
		return new Triplet<Double, Integer, Double>(times[0], tameia[0], arrivalTimes[0]);
	}
}
