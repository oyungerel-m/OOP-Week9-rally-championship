package main;
import java.util.*;

/**
 * Utility class with static methods for championship statistics.
 */
public class ChampionshipStatistics {
    
    /** Private constructor prevents instantiation of this utility class. */
    private ChampionshipStatistics() {} // prevent instantiation

    /** @return average points per driver */
    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        if (drivers.isEmpty()) return 0;
        int total = drivers.stream().mapToInt(Driver::getPoints).sum();
        return (double) total / drivers.size();
    }

    /** @return country with the highest total points */
    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        Map<String, Integer> countryPoints = new HashMap<>();
        for (Driver d : drivers) {
            countryPoints.merge(d.getCountry(), d.getPoints(), Integer::sum);
        }
        return countryPoints.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("N/A");
    }

    /** @return total number of races held */
    public static int getTotalRacesHeld() {
        return ChampionshipManager.getInstance().getTotalRaces();
    }
}