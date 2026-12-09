public class Car extends Vehicle {
    private int numberOfSeats;
    private boolean airConditioned;

    public Car(String vehicleNumber, String vehicleModel, String currentLocation,
                double farePerKm, int numberOfSeats, boolean airConditioned) {
        super(vehicleNumber, vehicleModel, currentLocation, farePerKm);
        this.numberOfSeats = numberOfSeats;
        this.airConditioned = airConditioned;
    }

    @Override
    public String getVehicleType() {
        return "Car";
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public String getDetails() {
        return "Car [" + getVehicleNumber() + ", " + getVehicleModel() + ", Seats=" + numberOfSeats
                + ", AC=" + airConditioned + ", Fare/km=" + getFarePerKm() + "]";
    }
}
