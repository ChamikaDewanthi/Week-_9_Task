package main;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Represents the management operations of championship.
 */
public class ChampionshipManager {

    private static ChampionshipManager instance;
    private List<Driver> drivers;
    private List<RallyRaceResult> races;
    private static int totalDrivers = 0;
    private static int totalRaces = 0;

    /**
     * Creates an instance of Championship Manager with a list of drivers and races.
     */
    private ChampionshipManager() {
        this.drivers = new ArrayList<>();
        this.races = new ArrayList<>();        
    }

    /**
     * Returns the instance of Championship Manager
     * @return the instance of Championship Manager
     */
    public static ChampionshipManager getInstance() {
        // Checks if already an instance is created
        if(instance == null) {
            // Creates a new instance if an instance has not been created
            instance = new ChampionshipManager();
        }
        return instance;
    }

    /**
     * Adds a driver to the drivers list
     * @param driver driver
     */
    public void registerDriver(Driver driver) {
        this.drivers.add(driver);
        // Increases drivers count
        totalDrivers ++;
    }

    /**
     * Adds a race to the races list
     * @param result race
     */
    public void addRaceResult(RallyRaceResult result) {
        races.add(result);
        // Increases races count
        totalRaces ++;
    }

    /**
     * Returns the standing of drivers
     * @return standing of drivers
     */
    public List<Driver> getDriverStandings() {
        // Sorts the drivers list in a descending order based on drivers' points
        drivers.sort(Comparator.comparingInt(Driver::getPoints).reversed());
        return drivers;
    }

    /**
     * Returns the driver with the most points
     * @return driver with the most points
     */
    public Driver getLeadingDriver() {
        // Sorts the drivers list in a descending order based on drivers' points
        drivers.sort(Comparator.comparingInt(Driver::getPoints).reversed());
        // Returns the driver at the top of the sorted list
        return drivers.get(0);
    }

    /**
     * Returns the total points of the championship
     * @return total points of the championship
     */
    public static int getTotalChampionshipPoints() {
        int total = 0;
        for(Driver driver: getInstance().drivers) {
            // Cumulates points from all drivers
            total += driver.getPoints();
        }
        return total;
    }

    /**
     * Displays the results of the championship
     */
    public void displayResults() {
        // Loops through list of races
        for(RallyRaceResult race: this.races) {
            System.out.println("Race: " + race.getRaceName() + "(" + race.getLocation() + ")");
            // Gets results of the race
            List<Driver> results = race.getResults();
            // Sorts the results in descending order
            results.sort(Comparator.comparingInt(Driver::getPoints).reversed());
            int count = 0;
            // Loops through list of results
            for(Driver driver: results) {
                count ++;
                System.out.println("Position " + count + ": " + driver.getName() + " - " + driver.getPoints() + " points");
            }
            System.out.println();
        }
    }

    /**
     * Returns the total count of drivers
     * @return total count of drivers
     */
    public static int getDriversCount() {
        return totalDrivers;
    }

    /**
     * Returns the total count of races
     * @return total count of races
     */
    public static int getRacesCount() {
        return totalRaces;
    }
    
}
