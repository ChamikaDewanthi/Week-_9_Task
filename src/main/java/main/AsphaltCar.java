package main;

/**
 * Represents an asphalt car.
 * <p>
 * Instances of this class are created with a make, model, horsepower and downforce.
 * </p>
 */
public class AsphaltCar extends RallyCar {

    private double downforce;

    /**
     * Creates an asphalt car.
     * @param make make of the car
     * @param model model of the car
     * @param horsepower horsepower of the car
     * @param downforce downforce of the car
     */
    public AsphaltCar(String make, String model, int horsepower, double downforce) {
        super(make, model, horsepower);
        this.downforce = downforce;
    }

    /**
     * Returns the downforce of the asphalt car.
     * @return downforce of the car
     */
    public double getDownforce() {
        return this.downforce;
    }

    /**
     * Calculate the performance of the asphalt car.
     * @return performance of the car
     */
    @Override
    public double calculatePerformance() {
        double performance = 0.6 * this.getHorsepower() + 0.4 * this.downforce;
        return performance;
    }
    
}
