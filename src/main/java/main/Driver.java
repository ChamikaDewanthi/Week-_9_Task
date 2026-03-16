package main;

/**
 * Represents a driver.
 * <p>
 * Instances of this class are created with a name, country and car.
 * </p>
 */
public class Driver {

    private String name;
    private String country;
    private int points;
    private RallyCar car;

    /**
     * Creates a driver.
     * @param name name of the driver
     * @param country country of the driver
     * @param car car of the driver
     */
    public Driver(String name, String country, RallyCar car) {
        this.name = name;
        this.country = country;
        this.points = 0;
        this.setCar(car);
    }

    /**
     * Returns the name of the driver.
     * @return name of the driver
     */
    public String getName() {
        return this.name;
    }

    /**
     * Returns the country of the driver.
     * @return country of the driver
     */
    public String getCountry() {
        return this.country;
    }

    /**
     * Returns the points of the driver.
     * @return points of the driver
     */
    public int getPoints() {
        return this.points;
    }

    /**
     * Returns the car of the driver.
     * @return car of the driver
     */
    public RallyCar getCar() {
        return this.car;
    }

    /**
     * Sets the car of the driver.
     * @param car car of the driver
     */
    public void setCar(RallyCar car) {
        this.car = car;
    }

    /**
     * Adds points to the driver.
     * @param points points of the driver
     */
    public void addPoints(int points) {
        this.points += points;
    }
    
}
