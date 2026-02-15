package HW;

public class TruckFactory extends VehicleFactory {

    private double capacity;
    private int axles;

    public TruckFactory(double capacity, int axles) {
        this.capacity = capacity;
        this.axles = axles;
    }

    public IVehicle createVehicle() {
        return new Truck(capacity, axles);
    }
}
