package main;

/**
 * Rally car optimized for asphalt surfaces.
 */

public class AsphaltCar extends RallyCar {
    /** Aerodynamic downforce in Newtons — key for asphalt grip. */
    private double downforce;

    public AsphaltCar(String make, String model, int horsepower, double downforce) {
        super(make, model, horsepower);
        this.downforce = downforce;
    }

    /** @return the downforce value */
    public double getDownforce() {
        return downforce;
    }

    /**
     * Calculates asphalt performance using downforce.
     * Formula: downforce * 4.0
     *
     * @return the asphalt performance rating
     */
    @Override
    public double calculatePerformance() {
        // Implementation for asphalt performance calculation
        return downforce * 4.0;
    }
    
}
