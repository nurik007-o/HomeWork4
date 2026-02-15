package HW;

public class MotorcycleFactory extends VehicleFactory {

    private String type;
    private int volume;

    public MotorcycleFactory(String type, int volume) {
        this.type = type;
        this.volume = volume;
    }

    public IVehicle createVehicle() {
        return new Motorcycle(type, volume);
    }
}
