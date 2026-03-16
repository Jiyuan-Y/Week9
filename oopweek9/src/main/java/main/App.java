package main;

/**
 * Demonstrates the Rally Championship Management System.
 */
public class App {
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance();

        RallyCar gravelCar1 = new GravelCar("Toyota", "GR Yaris Rally1", 380, 11.0);
        RallyCar gravelCar2 = new GravelCar("Hyundai", "i20 N Rally1", 370, 10.0);
        RallyCar asphaltCar1 = new AsphaltCar("Toyota", "GR Yaris Rally1", 400, 3.0);
        RallyCar asphaltCar2 = new AsphaltCar("Hyundai", "i20 N Rally1", 395, 2.5);

        Driver ogier = new Driver("Sébastien Ogier", "France", gravelCar1);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", gravelCar1);
        Driver tanak = new Driver("Ott Tänak", "Estonia", gravelCar2);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", gravelCar2);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyväskylä");
        race1.recordResult(ogier, 1, 25);
        race1.recordResult(tanak, 2, 18);
        race1.recordResult(rovanpera, 3, 15);
        race1.recordResult(neuville, 4, 12);
        manager.addRaceResult(race1);

        ogier.switchCar(asphaltCar1);
        rovanpera.switchCar(asphaltCar1);
        tanak.switchCar(asphaltCar2);
        neuville.switchCar(asphaltCar2);

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        race2.recordResult(rovanpera, 1, 25);
        race2.recordResult(neuville, 2, 18);
        race2.recordResult(ogier, 3, 15);
        race2.recordResult(tanak, 4, 12);
        manager.addRaceResult(race2);

        // Standings
        System.out.print(ChampionshipManager.getChampionshipStandings());
        System.out.println();

        // Leader
        Driver leader = ChampionshipManager.findLeadingDriver();
        System.out.println("===== CHAMPIONSHIP LEADER =====");
        if (leader != null) {
            System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");
        }
        System.out.println();

        // Statistics
        double average = ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDrivers());
        String averageText = String.format("%.2f", average).replace('.', ',');

        System.out.println("===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + Driver.getTotalDrivers());
        System.out.println("Total Races: " + ChampionshipStatistics.getTotalRacesHeld());
        System.out.println("Average Points Per Driver: " + averageText);
        System.out.println("Most Successful Country: "
                + ChampionshipStatistics.findMostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship Points: "
                + ChampionshipManager.calculateTotalChampionshipPoints());
        System.out.println();

        // Race results
        System.out.println("===== RACE RESULTS =====");
        System.out.print(race1.getRaceResults());
        System.out.println();
        System.out.print(race2.getRaceResults());
        System.out.println();

        // Car performance ratings
        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        System.out.printf("Gravel Car Performance: %.1f%n", gravelCar1.calculatePerformance());
        System.out.printf("Asphalt Car Performance: %.1f%n", asphaltCar1.calculatePerformance());
    }
}