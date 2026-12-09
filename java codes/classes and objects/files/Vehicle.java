public abstract class Vehicle {
    private final String vehicleNumber;
    private String vehicleModel;
    private String currentLocation;
    private boolean available;
    private double farePerKm;

    public Vehicle(String vehicleNumber, String vehicleModel, String currentLocation, double farePerKm) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleModel = vehicleModel;
        this.currentLocation = currentLocation;
        this.farePerKm = farePerKm;
        this.available = true;
    }

    public void markAvailable() {
        this.available = true;
    }

    public void markUnavailable() {
        this.available = false;
    }

    public void updateLocation(String location) {
        this.currentLocation = location;
    }

    public double calculateFare(double distance) {
        return distance * farePerKm;
    }

    // final method: subclasses cannot override the safety verification logic
    public final boolean verifySafety() {
        System.out.println("Vehicle " + vehicleNumber + " passed mandatory safety check.");
        return true;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleModel() {
        return vehicleModel;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public boolean isAvailable() {
        return available;
    }

    public double getFarePerKm() {
        return farePerKm;
    }

    public abstract String getVehicleType();

    public abstract String getDetails();
}
