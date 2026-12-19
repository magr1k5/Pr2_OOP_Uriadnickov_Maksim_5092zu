import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("Ford", 111);
        Bicycle bicycle = new Bicycle("BMX", 18);
        car.chargeBattery();

        Vehicle train = new Vehicle() {
            public void start() { System.out.println("????? ????????"); }
            public void stop() { System.out.println("????? ???????????"); }
            public double getSpeed() { return 100; }
        };

        Start start = () -> System.out.println("????? ??????????");
        Stop stop = () -> System.out.println("????? ???????? ? ??????");
        GetSpeed speed = () -> 50.0;
        Vehicle boat = new Vehicle() {
            public void start() { start.start(); }
            public void stop() { stop.stop(); }
            public double getSpeed() { return speed.getSpeed(); }
        };

        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(car);
        vehicles.add(bicycle);
        vehicles.add(train);
        vehicles.add(boat);
        for (Vehicle vehicle : vehicles) {
            vehicle.start();
            System.out.println("????????: " + vehicle.getSpeed());
            vehicle.stop();
        }
    }
}

interface Start{
    void start();
}
interface Stop {
    void stop();
}
interface GetSpeed {
    double getSpeed();
}


interface Vehicle
{
    void start();
    void stop();
    double getSpeed();
}


interface ElectricVehicle {
    void chargeBattery();
}

abstract class AbstractVehicle implements Vehicle {

    private String model;
    private double speed;

    public AbstractVehicle(String model , double speed) {
        this.model = model;
        this.speed = speed;
    }

    @Override
    public double getSpeed() {
        return speed;
    }

    @Override
    public abstract void start();

    @Override
    public abstract void stop();
}

class Car extends AbstractVehicle implements ElectricVehicle {

    public Car (String model , double speed) {
        super(model , speed);
    }
    @Override
    public void start() {
        System.out.println("Машина завелась: ");
    }
    @Override
    public void stop() {
        System.out.println("Машина остановилась: ");
    }
    @Override
    public void chargeBattery() {
        System.out.println("Машина подключена к зарядке: ");
    }
}

class Bicycle extends AbstractVehicle {
    public Bicycle (String model , double speed) {
        super(model , speed);
    }
    @Override
    public void start() {
        System.out.println("Начинаю крутить педали: ");
    }
    @Override
    public void stop() {
        System.out.println("Перестаю крутить педали: ");
    }
}