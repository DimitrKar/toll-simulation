# Toll Station Queue Simulation

A Java-based discrete-event simulation application that models traffic flow, toll booth utilization, and queue waiting times at a toll station under Poisson vehicle arrivals.

## Features

* **Poisson Arrivals:** Models incoming vehicle traffic using a Poisson arrival rate ($\lambda$, in cars per minute).
* **Dynamic Service Times:** Configures each toll booth with both a constant baseline delay and a variable service time component (in seconds).
* **Booth Selection Policies:** Supports both random booth selection (`true`) and shortest-queue selection (`false`).
* **Direct Batch Configuration:** Defines and executes multiple test cases directly inside `Main.java` for quick, reproducible experimentation without external input/output file parsing.
* **Maven Build:** Standard Maven project layout for clean compilation and executable JAR packaging.

## Requirements

* **Java JDK:** 17 or higher (tested up to JDK 25)
* **Apache Maven:** 3.8+

## Building the Project

From the project root directory, run:

```bash
mvn clean package
```

The executable JAR is generated at:

```text
target/toll-simulation-1.0.0.jar
```

## Running the Simulation

Execute the packaged JAR directly (no command-line arguments or input files are required):

```bash
java -jar target/toll-simulation-1.0.0.jar
```

Simulation metrics are printed directly to the standard console output.

## Configuring Test Cases

All simulation scenarios are configured inside `Main.java` using parallel arrays for `t` test cases:

* **`t`**: Number of test cases to execute.
* **`N`**: Number of toll booths for each test case.
* **`variableTimes`**: 2D array containing the variable service time (seconds) for each booth.
* **`constantTimes`**: 2D array containing the constant baseline service time (seconds) for each booth.
* **`randomChoice`**: `true` for random booth selection, `false` for shortest-queue selection.
* **`lamdas`**: Arrival rate ($\lambda$) in cars per minute.
* **`totalTime`**: Total simulation duration in seconds.

### Current Default Scenarios

The current configuration runs **4 test cases** with `N = 2` booths, random choice enabled (`true`), arrival rate $\lambda = 6$ cars/minute, and a total simulation time of `6048000` seconds (70 days), keeping the total mean service time constant at 15 s while shifting its composition between variable and constant delays:

| Test Case | Booths ($N$) | Variable Times (s) | Constant Times (s) | Random Choice | $\lambda$ (cars/min) | Total Time (s) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| 1 | 2 | `[15, 15]` | `[0, 0]` | `true` | 6 | 6048000 |
| 2 | 2 | `[10, 10]` | `[5, 5]` | `true` | 6 | 6048000 |
| 3 | 2 | `[5, 5]` | `[10, 10]` | `true` | 6 | 6048000 |
| 4 | 2 | `[0, 0]` | `[15, 15]` | `true` | 6 | 6048000 |

To test new scenarios, edit the arrays in `Main.java` and rebuild the project with `mvn clean package`.