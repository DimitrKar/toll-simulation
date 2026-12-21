public class Main {

	public static void main(String[] args) {
		
		//The number of toll booths in each test case
		int[] N = {2, 2, 2, 2, 1, 2};

		//totalServiceTime = constantTime + variableTime
		double[][] variableTimes = {{15, 15}, {15, 15}, {15, 15}, {15, 15}, {7.5}, {15, 15}}; 
		double[][] constantTimes = {{0, 0}, {2, 2}, {5, 5}, {10, 10}, {5}, {10, 10}};
		boolean[] randomChoiceTollBooth = {true, true, true, true, true, false};

		double lamdaCars = 6;

		//totalTime of each testcase
		double totalTime = 70*24*60*60;

		for (int i = 0; i < N.length; i++) {
			Simulation simulation = new Simulation(N[i], constantTimes[i], variableTimes[i], lamdaCars, totalTime, randomChoiceTollBooth[i]);
			simulation.runSimulation();
		}

	}
}