package main;
import java.util.*;

/**
 * Concrete implementation of RaceResult for a single rally race.
 */
public class RallyRaceResult implements RaceResult {
    private String raceName;                /** The official name of the race (e.g. "Rally Finland"). */
    private String location;                /** The location where the race is held (e.g. "Jyväskylä"). */
    private Map<Driver, Integer> results;   /** Maps each driver to their points earned in this race. */
    private List<Driver> finishOrder;       /** Drivers stored in finishing order. */

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new LinkedHashMap<>();
        this.finishOrder = new ArrayList<>();
    }

    /** @return the race name */
    public String getRaceName() { return raceName; }
    /** @return the race location */
    public String getLocation() { return location; }

     /**
     * Records a driver's result and adds points to their championship total.
     *
     * @param driver   the finishing driver
     * @param position their finishing position
     * @param points   points awarded
     */
    @Override
    public void recordResult(Driver driver, int position, int points) {
        results.put(driver, points);
        finishOrder.add(driver);
        driver.addPoints(points);
    }

     /**
     * Returns points this race gave to the specified driver.
     *
     * @param driver the driver to query
     * @return points earned, or 0 if driver not in this race
     */
    @Override
    public int getDriverPoints(Driver driver) {
        return results.getOrDefault(driver, 0);
    }

    /**
     * Returns drivers in the order they finished.
     *
     * @return unmodifiable list of drivers in finish order
     */
    @Override
    public List<Driver> getResults() {
        return Collections.unmodifiableList(finishOrder);
    }
}