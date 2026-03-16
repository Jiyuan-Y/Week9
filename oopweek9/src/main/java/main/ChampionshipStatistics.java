package main;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class for championship statistics.
 */
public class ChampionshipStatistics {
    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        if (drivers.isEmpty()) {
            return 0;
        }
        return (double) ChampionshipManager.calculateTotalChampionshipPoints() / drivers.size();
    }

    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        HashMap<String, Integer> countryPoints = new HashMap<>();

        for (Driver driver : drivers) {
            String country = driver.getCountry();
            int oldPoints = 0;

            if (countryPoints.containsKey(country)) {
                oldPoints = countryPoints.get(country);
            }

            countryPoints.put(country, oldPoints + driver.getTotalPoints());
        }

        String bestCountry = "";
        int bestPoints = -1;

        for (Map.Entry<String, Integer> entry : countryPoints.entrySet()) {
            String country = entry.getKey();
            int points = entry.getValue();

            if (points > bestPoints) {
                bestCountry = country;
                bestPoints = points;
            } else if (points == bestPoints && country.compareTo(bestCountry) < 0) {
                bestCountry = country;
            }
        }

        return bestCountry;
    }

    public static int getTotalRacesHeld() {
        return RallyRaceResult.getTotalRaces();
    }
}