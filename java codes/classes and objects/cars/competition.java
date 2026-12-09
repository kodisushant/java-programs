public class competition {
    public static void main(String[] args) {
        ElectricCar tesla = new ElectricCar("Tesla","Model E",80,500,200);
    ElectricCar toyota = new ElectricCar("Toyota", "Electric X",    70, 420, 180);

    System.out.println("Tesla Car Info:");
    tesla.displayCarInfo();
    System.out.println("\nToyota Car Info:");
    toyota.displayCarInfo();

    tesla.chargeBattery(80);
    toyota.chargeBattery(80);

    tesla.startingCar();
    toyota.startingCar();

    tesla.accelerate(20);
    tesla.accelerate(20);
    tesla.accelerate(20);

    toyota.accelerate(20);
    toyota.accelerate(20);
    toyota.accelerate(20);

    tesla.maintainCurrentSpeed();
    toyota.maintainCurrentSpeed();

    tesla.accelerate(100);
    tesla.accelerate(100);

    toyota.accelerate(100);
    toyota.accelerate(100);

    tesla.maintainCurrentSpeed();
    toyota.maintainCurrentSpeed();

    tesla.EstimateRange();
    toyota.EstimateRange();

    tesla.brake(50);
    tesla.brake(50);
    tesla.brake(50);
    tesla.brake(50);
    tesla.brake(50);
    toyota.brake(50);
    toyota.brake(50);
    toyota.brake(50);
    toyota.brake(50);
    toyota.brake(50);
    toyota.brake(50);
    toyota.brake(50);
    toyota.brake(50);

    }
}
