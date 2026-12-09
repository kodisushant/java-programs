public class Ride {
    private static int nextRideId = 1001;

    private int rideId;
    private Customer customer;
    private Driver driver;
    private Vehicle vehicle;
    private String pickupLocation;
    private String destination;
    private double distance;
    private double fare;
    private RideStatus status;
    private Payment payment;

    public Ride(Customer customer, Vehicle vehicle, String pickupLocation, String destination, double distance) {
        this.rideId = nextRideId++;
        this.customer = customer;
        this.vehicle = vehicle;
        this.pickupLocation = pickupLocation;
        this.destination = destination;
        this.distance = distance;
        this.fare = vehicle.calculateFare(distance);
        this.status = RideStatus.BOOKED;
    }

    public boolean assignDriver(Driver driver) {
        this.driver = driver;
        driver.markUnavailable();
        vehicle.markUnavailable();
        System.out.println("Driver " + driver.getName() + " assigned to ride " + rideId);
        return true;
    }

    public boolean startRide() {
        if (status != RideStatus.BOOKED) {
            System.out.println("Ride " + rideId + " cannot be started from status " + status);
            return false;
        }
        status = RideStatus.IN_PROGRESS;
        System.out.println("Ride " + rideId + " started. Status: " + status);
        return true;
    }

    public boolean completeRide() {
        if (status != RideStatus.IN_PROGRESS) {
            System.out.println("Ride " + rideId + " cannot be completed from status " + status);
            return false;
        }
        status = RideStatus.COMPLETED;
        if (driver != null) driver.markAvailable();
        vehicle.markAvailable();
        System.out.println("Ride " + rideId + " completed. Status: " + status);
        return true;
    }

    public boolean cancelRide() {
        if (status == RideStatus.COMPLETED) {
            System.out.println("Ride " + rideId + " is already completed and cannot be cancelled.");
            return false;
        }
        if (status == RideStatus.CANCELLED) {
            System.out.println("Ride " + rideId + " is already cancelled.");
            return false;
        }
        status = RideStatus.CANCELLED;
        if (driver != null) driver.markAvailable();
        vehicle.markAvailable();
        System.out.println("Ride " + rideId + " cancelled. Status: " + status);
        return true;
    }

    public void setStatus(RideStatus status) {
        this.status = status;
    }

    public void attachPayment(Payment payment) {
        this.payment = payment;
    }

    public int getRideId() {
        return rideId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Driver getDriver() {
        return driver;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public String getDestination() {
        return destination;
    }

    public double getDistance() {
        return distance;
    }

    public double getFare() {
        return fare;
    }

    public RideStatus getStatus() {
        return status;
    }

    public Payment getPayment() {
        return payment;
    }

    public String getSummary() {
        String driverName = (driver != null) ? driver.getName() : "N/A";
        String payStatus = (payment != null) ? payment.getPaymentStatus().toString() : "NO PAYMENT";
        return "Ride#" + rideId + " | Driver: " + driverName + " | Vehicle: " + vehicle.getDetails()
                + " | " + pickupLocation + " -> " + destination + " | Distance: " + distance + "km"
                + " | Fare: Rs." + fare + " | Status: " + status + " | Payment: " + payStatus;
    }
}
