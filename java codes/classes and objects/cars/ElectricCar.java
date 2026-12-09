class ElectricCar extends car {

    double batteryLevel;
    double batteryCapacity;
    ElectricCar(String company, String model, double batteryCapacity,double maxDrivingRange, double maxSpeed) {
        super(company, model, maxDrivingRange, maxSpeed); // Initialize maxDrivingRange and maxSpeed
        this.batteryCapacity = batteryCapacity;
        this.batteryLevel = 0.0; // Initially, the battery is empty
    }
    void startingCar(){
        if (batteryLevel <= 0) {
            System.out.println("Battery is empty. Please charge the battery before starting the car.");
            return;
        }
        super.startingCar();
    }
    void chargeBattery(double amount) {
        if (amount < 0) {
            System.out.println("Cannot charge with a negative amount.");
            return;
        }
        batteryLevel += amount;
        if (batteryLevel > batteryCapacity) {
            batteryLevel = batteryCapacity;
        }
        System.out.println("Battery charged. Current level: " + batteryLevel + " kWh.");
    }
    void displayBatteryLevel() {
        System.out.println("Current battery level: " + batteryLevel + " kWh.");
    }

    void EstimateRange() {
        double estimatedRange = (batteryLevel / batteryCapacity) *maxDrivingRange;
        System.out.println("Estimated driving range: " + estimatedRange + " km.");
    }

    void accelerate(double increment) {
        if (isRunning) {
            if (batteryLevel <= 0) {
                System.out.println("Battery is empty. Please charge the battery.");
                return;
            }
            super.accelerate(increment);
            // Decrease battery level based on speed and increment
            double batteryConsumption = increment * 0.05; // Example consumption rate
            batteryLevel -= batteryConsumption;
            if (batteryLevel < 0) {
                batteryLevel = 0;
            }
            System.out.println("Battery level after acceleration: " + batteryLevel + " kWh.");
        } else {
            System.out.println("Car is not running. Please start the car first.");
        }
    }
    void displayCarInfo() {
        System.out.println("Company: " + company);
        System.out.println("Model: " + model);
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
        System.out.println("Current Battery Level: " + batteryLevel + " kWh");
        System.out.println("Max Driving Range: " + maxDrivingRange + " km");
        System.out.println("Max Speed: " + maxSpeed + " km/h");
    }
    void brake(double decrement) {
        if (isRunning) {
            super.brake(decrement);
            // Optionally, you can implement regenerative braking to recharge the battery
            double regenerativeCharge = decrement * 0.02; // Example regenerative rate
            batteryLevel += regenerativeCharge;
            if (batteryLevel > batteryCapacity) {
                batteryLevel = batteryCapacity;
            }
            System.out.println("Battery level after braking: " + batteryLevel + " kWh.");
        } else {
            System.out.println("Car is not running. Please start the car first.");
        }
    }
    void stopppingCar() {
        super.stopppingCar();
        System.out.println("Car stopped. Current speed: " + speed + " km/h.");
    }
    
}
