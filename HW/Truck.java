package HW;

public class Truck implements IVehicle {

    private double capacity;
    private int axles;

    public Truck(double capacity, int axles) {
        this.capacity = capacity;
        this.axles = axles;
    }

    public void drive() {
        System.out.println("Грузовик едет. Грузоподъемность: " + capacity + " тонн");
    }

    public void refuel() {
        System.out.println("Заправка грузовика. Осей: " + axles);
    }
}
