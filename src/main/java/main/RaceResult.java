package main;

import java.util.List;

/**
 * Represents race result in the rally championship system.
 */
public interface RaceResult {

    /**
     * Records the result of a driver in a race.
     * @param driver   the driver who participated in the race
     * @param position the position of the driver
     * @param points   the number of points of the driver
     */
    public void recordResult(Driver driver, int position, int points);

    /**
     * Returns the points of a driver.
     * @param driver the driver
     * @return points of the driver
     */
    public int getDriverPoints(Driver driver);

    /**
     * Returns a list of drivers.
     * @return list of drivers
     */
    public List<Driver> getResults();
    
}
