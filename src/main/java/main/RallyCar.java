package main;

/**
 * Represents a car.
 * <p>
 * Instances of this class are created with a make, model and horsepower.
 * </p>
 */
public abstract class RallyCar {

    private String make;
    private String model;
    private int horsepower;

    /**
     * Creates a car.
     * @param make make of the car
     * @param model model of the car
     * @param horsepower horsepower of the car
     */
    public RallyCar(String make, String model, int horsepower) {
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }

    /**
     * Returns the make of the car.
     * @return make of the car
     */
    public String getMake() {
        return this.make;
    }

    /**
     * Returns the model of the car.
     * @return model of the car
     */
    public String getModel() {
        return this.model;
    }

    /**
     * Returns the horsepower of the car.
     * @return horsepower of the car
     */
    public int getHorsepower() {
        return this.horsepower;
    }

    /**
     * Calculate the performance of the car.
     * @return performance of the car
     */
    public abstract double calculatePerformance();
    
}
