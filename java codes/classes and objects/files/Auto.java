public class Auto extends Vehicle {
    private int maxPassengers;

    public Auto(String vehicleNumber, String vehicleModel, String currentLocation,
                double farePerKm, int maxPassengers) {
        super(vehicleNumber, vehicleModel, currentLocation, farePerKm);
        this.maxPassengers = maxPassengers;
    }

    @Override
    public String getVehicleType() {
        return "Auto";
    }

    public int getMaxPassengers() {
        return maxPassengers;
    }

    @Override
    public String getDetails() {
        return "Auto [" + getVehicleNumber() + ", " + getVehicleModel() + ", MaxPassengers=" + maxPassengers
                + ", Fare/km=" + getFarePerKm() + "]";
    }
}
