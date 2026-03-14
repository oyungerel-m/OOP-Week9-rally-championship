package main;
import java.util.*;

/**
 * Singleton class managing drivers and race results for the championship.
 */
public class ChampionshipManager {
    /** The single instance of this class (Singleton pattern). */
    private static ChampionshipManager instance;

    private List<Driver> drivers;           /** List of all registered drivers. */
    private List<RallyRaceResult> races;    /** List of all completed race results. */
    private static int totalDrivers = 0;    /** Total number of drivers registered — tracked statically. */
    private static int totalRaces = 0;      /** Total number of races added — tracked statically. */

    /** Private constructor prevents external instantiation (Singleton). */
    private ChampionshipManager() {
        drivers = new ArrayList<>();
        races = new ArrayList<>(); 
    }

    /** @return the single ChampionshipManager instance */
    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    /**
     * Registers a new driver in the championship.
     * Increments the static driver counter.
     */
    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers++;
    }

    /**
     * Adds a completed race result to the championship record.
     * Increments the static race counter.
     */
    public void addRaceResult(RallyRaceResult result) {
        races.add(result);
        totalRaces++;
    }

    /** @return drivers sorted by points descending */
    public static List<Driver> getDriverStandings() {
        List<Driver> sorted = new ArrayList<>(getInstance().drivers);
        sorted.sort((a, b) -> b.getPoints() - a.getPoints());
        return sorted;
    }

    /** @return the driver with the most points */
    public static Driver getLeadingDriver() {
        return getDriverStandings().stream().findFirst().orElse(null);
    }

    /** @return sum of all drivers' points */
    public static int getTotalChampionshipPoints() {
        return getInstance().drivers.stream().mapToInt(Driver::getPoints).sum();
    }

    /** @return all race results */
    public List<RallyRaceResult> getRaces() { return races; }

    /** @return all registered drivers */
    public List<Driver> getDrivers() { return drivers; }

    /** @return total races held so far */
    public int getTotalRaces() { return totalRaces; }

    /** @return total drivers registered so far */
    public static int getTotalDrivers() { return totalDrivers; }
}