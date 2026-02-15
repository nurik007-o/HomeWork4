package HW;

public class Motorcycle implements IVehicle {

    private String type;
    private int engineVolume;

    public Motorcycle(String type, int engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    public void drive() {
        System.out.println("Мотоцикл типа " + type + " движется");
    }

    public void refuel() {
        System.out.println("Заправка мотоцикла, объем двигателя: " + engineVolume);
    }
}
