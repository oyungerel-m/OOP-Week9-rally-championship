package main;

/**
 * Abstract base class representing a rally car.
 * Follows Single Responsibility and Open/Closed Principles.
 */

public abstract class RallyCar {
    private String make;        /** The manufacturer of the car (e.g. "Toyota"). */
    private String model;       /** The model name of the car (e.g. "GR Yaris Rally1"). */
    private int horsepower;     /** The engine power of the car in horsepower. */

    public RallyCar(String make, String model, int horsepower) {
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }

    /** @return the manufacturer name */
    public String getMake() {
        return make;
    }

    /** @return the model name */
    public String getModel() {
        return model;
    }

    /** @return the horsepower */
    public int getHorsepower() {
        return horsepower;
    }

    /**
     * Calculates a performance rating specific to the surface type.
     * Each subclass provides its own algorithm.
     *
     * @return a double representing the performance score
     */
    public abstract double calculatePerformance(); // Abstract method to be implemented by subclasses
}
