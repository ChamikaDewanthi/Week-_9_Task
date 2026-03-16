package main;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents rally race results.
 * <p>
 * Instances of this class are created with a name, location and list of results.
 * </p>
 */
public class RallyRaceResult implements RaceResult {

    private String raceName;
    private String location;
    private Map<Driver, Integer> results;

    /**
     * Creates a rally race.
     * @param raceName name of the race
     * @param location location of the race
     */
    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new HashMap<Driver,Integer>();
    }

    /**
     * Returns the name of the race.
     * @return name of the race
     */
    public String getRaceName() {
        return this.raceName;
    }

    /**
     * Returns the location of the race.
     * @return location of the race
     */
    public String getLocation() {
        return this.location;
    }

    /**
     * Records the result of a driver in the race.
     * @param driver the driver who participated in the race
     * @param position the position of the driver
     * @param points the number of points of the driver
     */
    @Override
    public void recordResult(Driver driver, int position, int points) {
        this.results.put(driver, points);
        driver.addPoints(points);        
    }

    /**
     * Returns the points of a driver.
     * @param driver the driver
     * @return points of the driver
     */
    @Override
    public int getDriverPoints(Driver driver) {
        return driver.getPoints();
    }

    /**
     * Returns a list of drivers.
     * @return list of drivers
     */
    @Override
    public List<Driver> getResults() {
        // Creates a list of results
        List<Driver> results = new ArrayList<>();
        for(Map.Entry<Driver, Integer> entry : this.results.entrySet()) {
            // Sets the driver
            String driverName = entry.getKey().getName();
            String driverCountry = entry.getKey().getCountry();
            RallyCar car = entry.getKey().getCar();
            Driver driver = new Driver(driverName, driverCountry, car);
            // Sets the points of the driver for the particular race
            driver.addPoints(entry.getValue());
            // Adds the driver to the results list
            results.add(driver);
        }
        return results;
    }

}