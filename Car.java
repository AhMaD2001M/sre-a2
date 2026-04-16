/**
 * A concrete product representing a Car.
 */
public class Car implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Driving the Car: Fast and comfortable.");
    }
}
