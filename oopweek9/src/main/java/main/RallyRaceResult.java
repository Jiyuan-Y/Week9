package main;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * Stores the result of one rally race.
 */
public class RallyRaceResult implements RaceResult {
    private String raceName;
    private String location;
    private TreeMap<Integer, Driver> results;
    private HashMap<Driver, Integer> pointsByDriver;
    private static int totalRaces = 0;

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new TreeMap<>();
        this.pointsByDriver = new HashMap<>();
        totalRaces++;
    }

    public String getRaceName() {
        return raceName;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public void recordResult(Driver driver, int position, int points) {
        results.put(position, driver);
        pointsByDriver.put(driver, points);
        driver.addPoints(points);
    }

    public int getPointsForDriver(Driver driver) {
        Integer points = pointsByDriver.get(driver);
        if (points == null) {
            return 0;
        }
        return points;
    }

    @Override
    public Map<Integer, Driver> getResults() {
        return results;
    }

    @Override
    public String getRaceResults() {
        StringBuilder text = new StringBuilder();
        text.append("Race: ").append(raceName).append(" (").append(location).append(")\n");

        for (Map.Entry<Integer, Driver> entry : results.entrySet()) {
            int position = entry.getKey();
            Driver driver = entry.getValue();
            int points = getPointsForDriver(driver);

            text.append(" Position ")
                .append(position)
                .append(": ")
                .append(driver.getName())
                .append(" - ")
                .append(points)
                .append(" points\n");
        }

        return text.toString();
    }

    public static int getTotalRaces() {
        return totalRaces;
    }
}