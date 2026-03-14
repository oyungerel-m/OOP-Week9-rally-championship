package main;

/**
 * Main entry point for the Rally Championship Management System.
 */

public class App 
{
    public static void main( String[] args )
    {
        // --- Setup ChampionshipManager ---
        ChampionshipManager manager = ChampionshipManager.getInstance();

        // --- Create cars ---
        GravelCar gravelCar = new GravelCar("Toyota", "GR Yaris Rally1", 380, 28.2);
        AsphaltCar asphaltCar = new AsphaltCar("Hyundai", "i20 N Rally1", 380, 118.0);

        // --- Register drivers ---
        Driver ogier     = new Driver("Sébastien Ogier", "France",  0, new GravelCar("Toyota", "GR Yaris", 380, 28.2));
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", 0, new GravelCar("Toyota", "GR Yaris", 380, 28.2));
        Driver tanak     = new Driver("Ott Tänak",       "Estonia", 0, new AsphaltCar("Ford", "Puma Rally1", 380, 115.0));
        Driver neuville  = new Driver("Thierry Neuville","Belgium", 0, new AsphaltCar("Hyundai", "i20 N", 380, 118.0));

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        // --- Race 1: Rally Finland (Gravel) ---
        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyväskylä");
        race1.recordResult(ogier,     1, 25);
        race1.recordResult(tanak,     2, 18);
        race1.recordResult(rovanpera, 3, 15);
        race1.recordResult(neuville,  4, 12);
        manager.addRaceResult(race1);

        // --- Switch cars before Race 2 (asphalt) ---
        ogier.setCar(asphaltCar);
        rovanpera.setCar(new AsphaltCar("Toyota", "GR Yaris Asphalt", 380, 120.0));

        // --- Race 2: Monte Carlo Rally (Asphalt) ---
        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        race2.recordResult(rovanpera, 1, 25);
        race2.recordResult(neuville,  2, 18);
        race2.recordResult(ogier,     3, 15);
        race2.recordResult(tanak,     4, 12);
        manager.addRaceResult(race2);

        // --- Display Championship Standings ---
        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        int rank = 1;
        for (Driver d : ChampionshipManager.getDriverStandings()) {
            System.out.printf("%d. %s (%s): %d points%n",
                    rank++, d.getName(), d.getCountry(), d.getPoints());
        }

        // --- Championship Leader ---
        Driver leader = ChampionshipManager.getLeadingDriver();
        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        System.out.printf("%s with %d points%n", leader.getName(), leader.getPoints());

        // --- Championship Statistics ---
        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getTotalDrivers());
        System.out.println("Total Races: " + ChampionshipStatistics.getTotalRacesHeld());
        System.out.printf("Average Points Per Driver: %.2f%n",
                ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDrivers()));
        System.out.println("Most Successful Country: " +
                ChampionshipStatistics.findMostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship Points: " +
                ChampionshipManager.getTotalChampionshipPoints());

        // --- Race Results ---
        System.out.println("\n===== RACE RESULTS =====");
        for (RallyRaceResult race : manager.getRaces()) {
            System.out.printf("Race: %s (%s)%n", race.getRaceName(), race.getLocation());
            int pos = 1;
            for (Driver d : race.getResults()) {
                System.out.printf("  Position %d: %s - %d points%n",
                        pos++, d.getName(), race.getDriverPoints(d));
            }
        }

        // --- Car Performance Ratings ---
        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        System.out.printf("Gravel Car Performance: %.1f%n", gravelCar.calculatePerformance());
        System.out.printf("Asphalt Car Performance: %.1f%n", asphaltCar.calculatePerformance());
    }
}
