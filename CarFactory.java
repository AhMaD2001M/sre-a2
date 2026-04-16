/**
 * Concrete factory for producing Cars.
 */
public class CarFactory extends VehicleFactory {
    @Override
    public Vehicle createVehicle() {
        return new Car();
    }
}
