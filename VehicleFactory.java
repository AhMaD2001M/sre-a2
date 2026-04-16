/**
 * The Abstract Creator class.
 * This class declares the factory method that will return an object of type Vehicle.
 */
public abstract class VehicleFactory {

    // The core Factory Method
    public abstract Vehicle createVehicle();

    // A helper method that demonstrates how we can use the factory method
    // without knowing the concrete class.
    public void startJourney() {
        Vehicle v = createVehicle();
        System.out.println("Journey is starting...");
        v.drive();
    }
}
