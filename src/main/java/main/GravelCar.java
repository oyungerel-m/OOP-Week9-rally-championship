package main;

/**
 * Rally car optimized for gravel surfaces.
 */

public class GravelCar extends RallyCar {
    /** Suspension travel in millimeters — key for gravel performance. */
    private double suspensionTravel;

    public GravelCar(String make, String model, int horsepower, double suspensionTravel) {
        super(make, model, horsepower);
        this.suspensionTravel = suspensionTravel;
    }

    /** @return the suspension travel in mm */
    public double getSuspensionTravel() {
        return suspensionTravel;
    }

    /**
     * Calculates gravel performance using suspension travel and horsepower.
     * Formula: (suspensionTravel * horsepower) / 25.308
     *
     * @return the gravel performance rating
     */
    @Override
    public double calculatePerformance() {
        // Implementation for gravel performance calculation
        return (suspensionTravel * getHorsepower()) / 25.3;
    }
}
