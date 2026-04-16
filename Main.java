/**
 * The Client Class.
 * Demonstrates the Factory Method pattern.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Factory Method Pattern Assignment ---\n");

        // 1. Create a Car using CarFactory
        VehicleFactory carFactory = new CarFactory();
        carFactory.startJourney(); 

        System.out.println();

        // 2. Create a Bike using BikeFactory
        VehicleFactory bikeFactory = new BikeFactory();
        bikeFactory.startJourney();

        System.out.println();

        // 3. Create a Truck using TruckFactory
        VehicleFactory truckFactory = new TruckFactory();
        truckFactory.startJourney();

        System.out.println("\n--- End of Assignment ---");
    }
}
