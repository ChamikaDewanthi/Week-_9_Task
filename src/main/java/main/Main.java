package main;

import java.util.ArrayList;
import java.util.List;

public class Main 
{
    public static void main( String[] args )
    {
        // Creates an instance of Championship Manager
        ChampionshipManager championshipManager = ChampionshipManager.getInstance();

        // Creates cars
        GravelCar car_1 = new GravelCar("Subaru", "WRX STI", 310, 108);
        AsphaltCar car_2 = new AsphaltCar("Ferrari", "488 Challenge", 500, 502);
        GravelCar car_3 = new GravelCar("Mitsubishi", "Lancer Evo X", 295, 205);
        AsphaltCar car_4 = new AsphaltCar("Porsche", "911 GT3 Cup", 450, 466);

        // Adds cars to a list
        List<RallyCar> cars = new ArrayList<>();
        cars.add(car_1);
        cars.add(car_2);
        cars.add(car_3);
        cars.add(car_4);

        // Creates drivers
        Driver driver_1 = new Driver("Sébastien Ogier", "France",car_1);
        Driver driver_2 = new Driver("Kalle Rovanperä", "Finland", car_2);
        Driver driver_3 = new Driver("Ott Tänak", "Estonia", car_3);
        Driver driver_4 = new Driver("Thierry Neuville", "Belgium", car_4);

        // Registers drivers
        championshipManager.registerDriver(driver_1);
        championshipManager.registerDriver(driver_2);
        championshipManager.registerDriver(driver_3);
        championshipManager.registerDriver(driver_4);

        // Creates races
        RallyRaceResult race_1 = new RallyRaceResult("Rally Finland", "Jyväskylä");
        RallyRaceResult race_2 = new RallyRaceResult("Monte Carlo Rally", "Monaco");

        // Adds races to race results
        championshipManager.addRaceResult(race_1);
        championshipManager.addRaceResult(race_2);

        // Records results of races
        race_1.recordResult(driver_1, 1, 25);
        race_1.recordResult(driver_3, 2, 18);
        race_1.recordResult(driver_2, 3, 15);
        race_1.recordResult(driver_4, 4, 12);

        race_2.recordResult(driver_2, 1, 25);
        race_2.recordResult(driver_4, 2, 18);
        race_2.recordResult(driver_1, 3, 15);
        race_2.recordResult(driver_3, 4, 12);

        // Gets standings of drivers
        List<Driver> drivers = championshipManager.getDriverStandings();

        // Displays the drivers based on the final standing
        System.out.println("\n===== RANKING =====");
        int count = 0;
        for(Driver driver: drivers) {
            count ++;
            System.out.println(count +  ". " + driver.getName() + " (" + driver.getCountry() + ") : " + driver.getPoints() + " points");
        }

        // Displays the driver with the most points
        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        String champion = championshipManager.getLeadingDriver().getName() + " with " + championshipManager.getLeadingDriver().getPoints() + " points";
        System.out.println(champion);

        // Displays overall statistics of the championship
        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getDriversCount());
        System.out.println("Total Races: " + ChampionshipStatistics.getTotalRacesHeld());
        System.out.println("Average Points Per Driver: " + ChampionshipStatistics.calculateAveragePointsPerDriver(drivers));
        System.out.println("Most Successful Country: " + ChampionshipStatistics.findMostSuccessfulCountry(drivers));
        System.out.println("Total Championship Points: " + ChampionshipManager.getTotalChampionshipPoints());

        // Displays results of races
        System.out.println("\n===== RACE RESULTS =====");
        championshipManager.displayResults();

        // Displays performance values of cars
        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        double gravelPerformance = 0;
        double asphaltPerformance = 0;
        for(RallyCar car: cars) {
            if(car instanceof AsphaltCar) {
                asphaltPerformance += car.calculatePerformance();
            }
            else if(car instanceof GravelCar) {
                gravelPerformance += car.calculatePerformance();
            }
        }
        System.out.println("Gravel Car Performance: " + gravelPerformance);
        System.out.println("Asphalt Car Performance: " + asphaltPerformance);

        // Switches cars
        System.out.println("\n===== SWITCHING CARS =====");
        System.out.println(driver_2.getName() + " has used " +  driver_2.getCar().getModel() + " for Rally Finland & Monte Carlo Rally races.");
        System.out.println(driver_2.getName() + " switching car...");
        driver_2.setCar(car_4);

        // Creates a new race and records results
        RallyRaceResult race_3 = new RallyRaceResult("Formula", "USA");
        championshipManager.addRaceResult(race_3);
        race_3.recordResult(driver_1, 4, 12);
        race_3.recordResult(driver_2, 2, 18);
        race_3.recordResult(driver_3, 1, 25);
        race_3.recordResult(driver_4, 3, 15);
        System.err.println(driver_2.getName() + " used " + driver_2.getCar().getModel() + " for Formula race.");

        // Displays new rankings
        System.out.println("\n===== NEW RANKING =====");
        drivers = championshipManager.getDriverStandings();
        count = 0;
        for(Driver driver: drivers) {
            count ++;
            System.out.println(count +  ". " + driver.getName() + " (" + driver.getCountry() + ") : " + driver.getPoints() + " points");
        }

        // Displays the new champion with the most points
        System.out.println("\n===== NEW CHAMPIONSHIP LEADER =====");
        champion = championshipManager.getLeadingDriver().getName() + " with " + championshipManager.getLeadingDriver().getPoints() + " points";
        System.out.println(champion);

        // Displays new overall statistics of the championship
        System.out.println("\n===== NEW CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getDriversCount());
        System.out.println("Total Races: " + ChampionshipStatistics.getTotalRacesHeld());
        System.out.println("Average Points Per Driver: " + ChampionshipStatistics.calculateAveragePointsPerDriver(drivers));
        System.out.println("Most Successful Country: " + ChampionshipStatistics.findMostSuccessfulCountry(drivers));
        System.out.println("Total Championship Points: " + ChampionshipManager.getTotalChampionshipPoints());

        // Displays new results of races
        System.out.println("\n===== NEW RACE RESULTS =====");
        championshipManager.displayResults();

    }
}