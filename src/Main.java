public class Main {
    public static void main(String[] args) {
        Car car1 = new Car("Ford" , 111);

        car1.start();
        car1.stop();
        car1.chargeBattery();
        System.out.println("Скорость автомобиля: " + car1.getSpeed());
        Bicycle bic1 = new Bicycle("BMX" , 18);

        bic1.start();
        bic1.stop();
        System.out.println("Скорость велосипеда: " + bic1.getSpeed());

        Vehicle train = new Vehicle() {
            @Override
            public void start() {
                System.out.println("Поезд тронулся: ");
            }

            @Override
            public void stop() {
                System.out.println("Поезд остановился: ");
            }

            @Override
            public double getSpeed() {
                return 100;
            }
        };
        train.start();
        train.stop();
        System.out.println(train.getSpeed());

        Start    st   = () -> System.out.println("Катер отчаливает");
        Stop     sto  = () -> System.out.println("Катер пристает к берегу");
        GetSpeed gets = () -> 50.0;

        Vehicle boat = new Vehicle() {
            @Override public void start()      { st.start(); }
            @Override public void stop()       { sto.stop(); }
            @Override public double getSpeed() { return gets.getSpeed(); }
        };

        boat.start();
        boat.stop();
        System.out.println("Скорость катера: " + boat.getSpeed());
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