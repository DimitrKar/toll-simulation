public class Main {
    public static void main(String[] args) {
        int t = 4;
        int[] N = {2, 2, 2, 2, 2};
        double[][] variableTimes = {{15, 15}, {10, 10}, {5, 5}, {0, 0}};
        double[][] constantTimes = {{0, 0}, {5, 5}, {10, 10}, {15, 15}};
        boolean[] randomChoice = {true, true, true, true};
        double[] lamdas = {6, 6, 6, 6};
        int[] totalTime = {6048000, 6048000, 6048000, 6048000};

        for(int i = 0; i < t; i++) {
            Simulation simulation = new Simulation(N[i], variableTimes[i], constantTimes[i], randomChoice[i], lamdas[i], totalTime[i]);
            simulation.runSimulation();
        }
    }
}