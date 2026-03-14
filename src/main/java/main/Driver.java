package main;

/**
 * Represents a rally driver with a name, country, points, and assigned car.
 */

public class Driver {
    private String name;        /** The full name of the driver. */
    private String country;     /** The country the driver represents. */
    private int points;         /** The total championship points accumulated by the driver. */ 
    private RallyCar car;       /** The rally car assigned to the driver. */

    public Driver(String name, String country, int points, RallyCar car) {
        this.name = name;
        this.country = country;
        this.points = 0;
        this.car = car;
    }

    /** @return the driver's name */
    public String getName() {
        return name;
    }

    /** @return the driver's country */
    public String getCountry() {
        return country;
    }

    /** @return the driver's total points */
    public int getPoints() {
        return points;
    }

    /** @return the rally car assigned to the driver */
    public RallyCar getCar() {
        return car;
    }


    /**
     * Replaces the driver's current car with a new one.
     * Used when switching between gravel and asphalt cars.
     *
     * @param car the new rally car to assign
     */
    public void setCar(RallyCar car) {
        this.car = car;
    }

    /**
     * Adds points to the driver's championship total.
     *
     * @param pts the number of points to add
     */
    public void addPoints(int points) {
        this.points += points;
    }
}
