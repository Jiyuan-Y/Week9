package main;

import java.util.Map;

/**
 * Interface for race result operations.
 */
public interface RaceResult {
    void recordResult(Driver driver, int position, int points);
    Map<Integer, Driver> getResults();
    String getRaceResults();
}