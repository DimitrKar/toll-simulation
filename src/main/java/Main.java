import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Διαβάζει τα test cases από αρχείο .txt και τρέχει μία προσομοίωση για καθένα.
 *
 * <p>Χρήση: {@code java -jar toll-simulation-1.0.0.jar input.txt}
 *
 * <p>Μορφή αρχείου (tokens χωρισμένα με κενά ή αλλαγές γραμμής, το # ξεκινά σχόλιο):
 *
 * <pre>
 * T                    αριθμός test cases
 * και για κάθε test case:
 *   N                  αριθμός ταμείων
 *   v1 ... vN          μεταβλητοί χρόνοι των ταμείων (δευτερόλεπτα)
 *   c1 ... cN          σταθεροί χρόνοι των ταμείων (δευτερόλεπτα)
 *   true | false       random choice (true) ή πιο άδειο ταμείο (false)
 *   lamda              αμάξια ανά λεπτό
 *   totalTime          συνολικός χρόνος προσομοίωσης (δευτερόλεπτα)
 * </pre>
 */
public class Main {

  private static List<String> tokens = new ArrayList<>();
  private static int position = 0;

  public static void main(String[] args) {
    if (args.length != 1) {
      System.err.println("Usage: java -jar toll-simulation-1.0.0.jar <input-file>");
      System.exit(1);
    }

    try {
      readTokens(Path.of(args[0]));
      int testCases = readInt("number of test cases");
      if (testCases < 1) {
        throw new IllegalArgumentException("The number of test cases must be at least 1.");
      }

      for (int t = 1; t <= testCases; t++) {
        String where = "test case " + t;

        int n = readInt(where + ": number of booths");
        if (n < 1) {
          throw new IllegalArgumentException(where + ": the number of booths must be at least 1.");
        }
        double[] variableTimes = readDoubles(n, where + ": variable time");
        double[] constantTimes = readDoubles(n, where + ": constant time");
        boolean randomChoice = readBoolean(where + ": random choice");
        double lamdaCars = readDouble(where + ": lamda");
        double totalTime = readDouble(where + ": total time");

        for (int i = 0; i < n; i++) {
          if (variableTimes[i] <= 0 || constantTimes[i] < 0 || constantTimes[i] > variableTimes[i]) {
            throw new IllegalArgumentException(
                where + ": booth " + (i + 1) + " needs 0 <= constant time <= variable time.");
          }
        }
        if (lamdaCars <= 0 || totalTime <= 0) {
          throw new IllegalArgumentException(where + ": lamda and total time must be positive.");
        }

        System.out.println("=== Test case " + t + " ===");
        Simulation simulation =
            new Simulation(n, constantTimes, variableTimes, lamdaCars, totalTime, randomChoice);
        simulation.runSimulation();
      }

      if (position < tokens.size()) {
        throw new IllegalArgumentException("Unexpected extra data: '" + tokens.get(position) + "'");
      }
    } catch (IOException e) {
      System.err.println("Cannot read '" + args[0] + "': " + e.getMessage());
      System.exit(1);
    } catch (IllegalArgumentException e) {
      System.err.println("Invalid input file: " + e.getMessage());
      System.exit(1);
    }
  }

  private static void readTokens(Path file) throws IOException {
    for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
      int comment = line.indexOf('#');
      String content = comment >= 0 ? line.substring(0, comment) : line;
      for (String token : content.trim().split("\\s+")) {
        if (!token.isEmpty()) {
          tokens.add(token);
        }
      }
    }
  }

  private static String next(String what) {
    if (position >= tokens.size()) {
      throw new IllegalArgumentException("Unexpected end of file while reading " + what + ".");
    }
    return tokens.get(position++);
  }

  private static int readInt(String what) {
    String token = next(what);
    try {
      return Integer.parseInt(token);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException(
          "Expected an integer for " + what + " but got '" + token + "'.");
    }
  }

  private static double readDouble(String what) {
    String token = next(what);
    try {
      return Double.parseDouble(token);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException(
          "Expected a number for " + what + " but got '" + token + "'.");
    }
  }

  private static double[] readDoubles(int n, String what) {
    double[] values = new double[n];
    for (int i = 0; i < n; i++) {
      values[i] = readDouble(what + " #" + (i + 1));
    }
    return values;
  }

  private static boolean readBoolean(String what) {
    String token = next(what);
    if (token.equalsIgnoreCase("true")) {
      return true;
    }
    if (token.equalsIgnoreCase("false")) {
      return false;
    }
    throw new IllegalArgumentException(
        "Expected true or false for " + what + " but got '" + token + "'.");
  }
}