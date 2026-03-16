package main;

/**
 * Represents a gravel car.
 * <p>
 * Instances of this class are created with a make, model, horsepower and suspension travel.
 * </p>
 */
public class GravelCar extends RallyCar {

    private double suspensionTravel;

    /**
     * Creates a gravel car.
     * @param make make of the car
     * @param model model of the car
     * @param horsepower horsepower of the car
     * @param suspensionTravel suspension travel of the car
     */
    public GravelCar(String make, String model, int horsepower, double suspensionTravel) {
        super(make, model, horsepower);
        this.suspensionTravel = suspensionTravel;
    }

    /**
     * Returns the suspension travel of the gravel car.
     * @return suspension travel of the car
     */
    public double getSuspensionTravel() {
        return this.suspensionTravel;
    }

    /**
     * Calculate the performance of the gravel car.
     * @return performance of the car
     */
    @Override
    public double calculatePerformance() {
        double performance = 0.7 * this.getHorsepower() + 0.3 * this.suspensionTravel;
        return performance;
    }
    
}
