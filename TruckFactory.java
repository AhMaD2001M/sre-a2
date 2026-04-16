/**
 * Concrete factory for producing Trucks.
 */
public class TruckFactory extends VehicleFactory {
    @Override
    public Vehicle createVehicle() {
        return new Truck();
    }
}
