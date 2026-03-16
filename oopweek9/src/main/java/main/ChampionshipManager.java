package main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Singleton manager for the rally championship.
 */
public class ChampionshipManager {
    private static ChampionshipManager instance;
    private List<Driver> drivers;
    private List<RaceResult> races;

    private ChampionshipManager() {
        drivers = new ArrayList<>();
        races = new ArrayList<>();
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
    }

    public void addRaceResult(RaceResult race) {
        races.add(race);
    }

    public List<Driver> getDrivers() {
        return drivers;
    }

    public List<RaceResult> getRaces() {
        return races;
    }

    public static String getChampionshipStandings() {
        List<Driver> sortedDrivers = new ArrayList<>(getInstance().drivers);

        Collections.sort(sortedDrivers, new Comparator<Driver>() {
            @Override
            public int compare(Driver a, Driver b) {
                return b.getTotalPoints() - a.getTotalPoints();
            }
        });

        StringBuilder text = new StringBuilder();
        for (int i = 0; i < sortedDrivers.size(); i++) {
            Driver driver = sortedDrivers.get(i);
            text.append(i + 1)
                .append(". ")
                .append(driver.getName())
                .append(" (")
                .append(driver.getCountry())
                .append("): ")
                .append(driver.getTotalPoints())
                .append(" points\n");
        }

        return text.toString();
    }

    public static Driver findLeadingDriver() {
        List<Driver> drivers = getInstance().drivers;
        if (drivers.isEmpty()) {
            return null;
        }

        Driver leader = drivers.get(0);
        for (int i = 1; i < drivers.size(); i++) {
            Driver current = drivers.get(i);
            if (current.getTotalPoints() > leader.getTotalPoints()) {
                leader = current;
            }
        }
        return leader;
    }

    public static int calculateTotalChampionshipPoints() {
        int total = 0;
        List<Driver> drivers = getInstance().drivers;

        for (Driver driver : drivers) {
            total += driver.getTotalPoints();
        }

        return total;
    }
}