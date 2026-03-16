package main;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents overall results of rally championship.
 */
public class ChampionshipStatistics {

    /**
     * Calculates the average number of points per driver.
     * @param drivers list of drivers
     * @return average number of points per driver
     */
    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        double count = drivers.size();
        if(count == 0) {
            // Returns zero if the list of drivers is empty
            return 0;
        }
        double totalPoints = 0;
        for(Driver driver: drivers) {
            // Calculates the sum of points
            totalPoints += driver.getPoints();
        }
        // Calculates the average
        double average = totalPoints/count;
        return average;
    }

    /**
     * Finds the country with the most number of points.
     * @param drivers list of drivers
     * @return country with the most number of points
     */
    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        // Creates a key-value pair to store country name and points
        Map<String, Integer> countryPoints = new HashMap<>();
        for(Driver driver: drivers) {
            String country = driver.getCountry();
            // Cumulates the points for the country
            int points = driver.getPoints() + countryPoints.getOrDefault(country, 0);
            countryPoints.put(country, points);
        }
        String mostSuccessfulCountry = null;
        int maxPoints = 0;
        for (Map.Entry<String, Integer> entry : countryPoints.entrySet()) {
            // Compares points of the current country with the maximum number of points
            if (entry.getValue() > maxPoints) {
                // Sets points and country, if the points is greater than the maximum number of points
                maxPoints = entry.getValue();
                mostSuccessfulCountry = entry.getKey();
            }
        }
        return mostSuccessfulCountry;
    }

    /**
     * Returns the total number of races.
     * @return total number of races
     */
    public static int getTotalRacesHeld() {
        return ChampionshipManager.getRacesCount();
    }
    
}