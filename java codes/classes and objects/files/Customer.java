import java.util.ArrayList;
import java.util.List;

public class Customer {
    private int customerId;
    private String name;
    private String mobileNumber;
    private List<Ride> rideHistory;

    public Customer(int customerId, String name, String mobileNumber) {
        this.customerId = customerId;
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.rideHistory = new ArrayList<>();
    }

    public Ride bookRide(Vehicle vehicle, String pickup, String destination, double distance) {
        Ride ride = new Ride(this, vehicle, pickup, destination, distance);
        rideHistory.add(ride);
        vehicle.markUnavailable();
        System.out.println(name + " booked ride " + ride.getRideId() + " (" + pickup + " -> " + destination + ")");
        return ride;
    }

    public boolean rateDriver(Driver driver, int rating) {
        return driver.addRating(rating);
    }

    public Ride[] getRideHistory() {
        return rideHistory.toArray(new Ride[0]);
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void addRideToHistory(Ride ride) {
        if (!rideHistory.contains(ride)) {
            rideHistory.add(ride);
        }
    }
}
