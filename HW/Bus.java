package HW;

public class Bus implements IVehicle {

    private int passengers;
    private String route;

    public Bus(int passengers, String route) {
        this.passengers = passengers;
        this.route = route;
    }

    public void drive() {
        System.out.println("Автобус едет по маршруту " + route);
    }

    public void refuel() {
        System.out.println("Заправка автобуса. Пассажиров: " + passengers);
    }
}
