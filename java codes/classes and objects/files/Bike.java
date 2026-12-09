public class Bike extends Vehicle {
    private boolean helmetAvailable;

    public Bike(String vehicleNumber, String vehicleModel, String currentLocation,
                double farePerKm, boolean helmetAvailable) {
        super(vehicleNumber, vehicleModel, currentLocation, farePerKm);
        this.helmetAvailable = helmetAvailable;
    }

    @Override
    public String getVehicleType() {
        return "Bike";
    }

    public boolean isHelmetAvailable() {
        return helmetAvailable;
    }

    @Override
    public String getDetails() {
        return "Bike [" + getVehicleNumber() + ", " + getVehicleModel() + ", Helmet=" + helmetAvailable
                + ", Fare/km=" + getFarePerKm() + "]";
    }
}
