package main;
import java.util.List;

/**
 * Interface for recording and retrieving race results.
 * Follows Interface Segregation Principle.
 */

public interface RaceResult {
     /**
     * Records a driver's finishing position and points for this race.
     *
     * @param driver   the driver who finished
     * @param position their finishing position (1 = first)
     * @param points   the points awarded for that position
     */
    void recordResult(Driver driver, int position, int points);

    /**
     * Returns the points this race awarded to a specific driver.
     *
     * @param driver the driver to look up
     * @return points earned in this race, or 0 if not found
     */
    int getDriverPoints(Driver driver);

    /**
     * Returns the list of drivers in finishing order.
     *
     * @return ordered list of drivers
     */
    List<Driver> getResults();
}